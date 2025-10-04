package lacomermexico.task;


import lacomermexico.interaction.ExitPrintPreview;
import lacomermexico.models.ObtenerTexto;
import net.serenitybdd.core.steps.Instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.JavaScriptClick;
import net.serenitybdd.screenplay.actions.Switch;
import net.serenitybdd.screenplay.waits.WaitUntil;


import static lacomermexico.userInterface.CarritoUI.*;
import static lacomermexico.userInterface.DepartamentoUI.*;
import static lacomermexico.userInterface.HomeUI.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CompraTask implements Task {



    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Click.on(BTN_ACEPTAR),
                Click.on(BTN_CONTINUAR),
                Click.on(BTN_EN_OTRO_MOMENTO),
                JavaScriptClick.on(BTN_FECHA),
                Click.on(BTN_ACEPTAR_FECHA),
                Click.on(BTN_CONTINUAR_B),
                Click.on(BTN_CONTRA_ENTREGA),
                Click.on(BTN_EFECTIVO),
                Click.on(BTN_CONTINUAR_PAGO),
                Click.on(BTN_CONFIRMAR_PEDIDO));

                  ExitPrintPreview.on();



        actor.attemptsTo(

                WaitUntil.the(BTN_CONTINUAR_HOME, isVisible()).forNoMoreThan(150).seconds(),
                Click.on(BTN_CONTINUAR_HOME),
                Switch.toFrame("kampyleInvite"),
                Click.on(BTN_NO_ENCUESTA),
                Switch.toDefaultContext(),
                WaitUntil.the(BTN_MI_CUENTA, isVisible()).forNoMoreThan(150).seconds(),
                Click.on(BTN_MI_CUENTA),
                Click.on(BTN_MIS_PEDIDOS),
                Click.on(BTN_EDITAR_PEDIDOS),
                Click.on(BTN_CANCELAR_PEDIDO),
                Click.on(BTN_ACEPTAR_CANCELACION)

        );

        String textoDelElemento = actor.asksFor(ObtenerTexto.del(BTN_CARRITO));

        System.out.println(textoDelElemento);
    }

    public static CompraTask on() {
        return Instrumented.instanceOf(CompraTask.class).withProperties();
    }
}
