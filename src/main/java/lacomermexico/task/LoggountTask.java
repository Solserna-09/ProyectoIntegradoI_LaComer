package lacomermexico.task;


import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static lacomermexico.userInterface.CarritoUI.BTN_MI_CUENTA;
import static lacomermexico.userInterface.MiCuentaUI.BTN_ACEPTAR_SALIR;
import static lacomermexico.userInterface.MiCuentaUI.BTN_SALIR;

public class LoggountTask implements Task {


    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(BTN_MI_CUENTA),
                Click.on(BTN_SALIR),
                Click.on(BTN_ACEPTAR_SALIR)
        );

    }

    public static LoggountTask on() {
        return Instrumented.instanceOf(LoggountTask.class).withProperties();
    }
}
