package lacomermexico.task;


import lacomermexico.models.setdata.laComerMexicoLoombokData;
import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.JavaScriptClick;
import net.serenitybdd.screenplay.conditions.Check;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static lacomermexico.userInterface.HomeUI.*;
import static lacomermexico.userInterface.MiCuentaUI.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CarritoTask implements Task {
    private final laComerMexicoLoombokData cajaMenorLoombokData;

    public CarritoTask(laComerMexicoLoombokData cajaMenorLoombokData) {
        this.cajaMenorLoombokData = cajaMenorLoombokData;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(BTN_ACEPTAR_TERMINOS),
                JavaScriptClick.on(BTN_DEPARTAMENTO.of(cajaMenorLoombokData.getDepartamento())),
                Click.on(BTN_CLASE_ARTICULO.of(cajaMenorLoombokData.getClase())),
                Click.on(BTN_ARTICULO.of(cajaMenorLoombokData.getArticulo())),
                WaitUntil.the(BTN_VALOR, isVisible()).forNoMoreThan(150).seconds(),
                Click.on(BTN_VALOR),
                WaitUntil.the(BTN_SOLICITAR, isVisible()).forNoMoreThan(150).seconds(),
                Click.on(BTN_SOLICITAR),
                WaitUntil.the(BTN_CARRITO, isVisible()).forNoMoreThan(150).seconds(),
                JavaScriptClick.on(BTN_CARRITO),
                Click.on(BTN_RECOGER_TIENDA)
        );

    }

    public static CarritoTask on(laComerMexicoLoombokData cajaMenorLoombokData) {
        return Instrumented.instanceOf(CarritoTask.class).withProperties(cajaMenorLoombokData);
    }
}
