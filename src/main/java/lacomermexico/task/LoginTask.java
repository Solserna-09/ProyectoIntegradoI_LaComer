package lacomermexico.task;


import lacomermexico.models.setdata.laComerMexicoLoombokData;
import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import static lacomermexico.userInterface.HomeUI.*;

public class LoginTask implements Task {
    private final laComerMexicoLoombokData cajaMenorLoombokData;

    public LoginTask(laComerMexicoLoombokData cajaMenorLoombokData) {
        this.cajaMenorLoombokData = cajaMenorLoombokData;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(cajaMenorLoombokData.getCorreo()).into(TXT_CORREO),
                Enter.theValue(cajaMenorLoombokData.getClave()).into(TXT_CLAVE),
                Click.on(BTN_ENTRAR));

    }

    public static LoginTask on(laComerMexicoLoombokData cajaMenorLoombokData) {
        return Instrumented.instanceOf(LoginTask.class).withProperties(cajaMenorLoombokData);
    }
}
