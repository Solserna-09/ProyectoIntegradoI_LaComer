package lacomermexico.interaction;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;

import java.awt.*;
import java.awt.event.KeyEvent;

import static lacomermexico.userInterface.DepartamentoUI.BTN_IMPRIMIR;
import static net.serenitybdd.core.Serenity.getDriver;

public class ExitPrintPreview implements Task {
    private String primeraPestana;
    @Override
    public <T extends Actor> void performAs(T actor) {
        primeraPestana = getDriver().getWindowHandle();

        actor.attemptsTo(
                Click.on(BTN_IMPRIMIR)
        );
        try {
            Thread.sleep(2000);
            Robot robot = new Robot();
            robot.keyPress(KeyEvent.VK_ESCAPE);
            robot.keyRelease(KeyEvent.VK_ESCAPE);
            Thread.sleep(2000);
        } catch (AWTException | InterruptedException e) {
            throw new RuntimeException(e);
        }


        BrowseTheWeb.as(actor).getDriver().switchTo().defaultContent();
        BrowseTheWeb.as(actor).getDriver().switchTo().window(primeraPestana);
    }
    public static ExitPrintPreview on() {
        return new ExitPrintPreview();
    }
}