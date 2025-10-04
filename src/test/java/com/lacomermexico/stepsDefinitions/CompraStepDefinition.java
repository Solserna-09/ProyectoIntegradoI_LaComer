package com.lacomermexico.stepsDefinitions;



import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import lacomermexico.interaction.NavigateTo;
import lacomermexico.models.setdata.laComerMexicoLoombokData;
import lacomermexico.question.ElementoPresente;
import lacomermexico.task.CompraTask;
import lacomermexico.task.CarritoTask;
import lacomermexico.task.LoggountTask;
import lacomermexico.task.LoginTask;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;


import static lacomermexico.userInterface.HomeUI.BTN_CARRITO;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;

import net.serenitybdd.screenplay.Actor;
import net.thucydides.core.annotations.Managed;
import org.openqa.selenium.WebDriver;

public class CompraStepDefinition {

    private Actor testActor;

    @Managed
    WebDriver driver;

    @Before
    public void setStage() {
        WebDriverManager.chromedriver().setup();
        testActor = Actor.named("Test").can(BrowseTheWeb.with(driver));
    }

    @Given("que el usuario se encuentre en la pagina web {string}")
    public void queElUsuarioSeEncuentreEnLaPaginaWeb(String url) {
        testActor.attemptsTo(NavigateTo.someUrl(url));
    }

    @When("realice la compra")
    public void realiceLaCompra(DataTable table) {
        testActor.wasAbleTo(
                CarritoTask.on(laComerMexicoLoombokData.setData(table).get(0)),
                LoginTask.on(laComerMexicoLoombokData.setData(table).get(0)),
                CompraTask.on(),
                LoggountTask.on()
        );

    }
    @Then("visualizara un mensaje de compra exitosa")
    public void visualizaraUnMensajeDeCompraExitosa() {
        testActor.should(
                seeThat("el logo está presente",
                        ElementoPresente.en(BTN_CARRITO)
                )
        );
    }
}