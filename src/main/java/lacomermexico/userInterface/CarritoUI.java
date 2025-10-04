package lacomermexico.userInterface;

import net.serenitybdd.screenplay.targets.Target;

public class CarritoUI {

    public static final Target BTN_CONTINUAR_HOME= Target.the("boton continuar en el home").locatedBy("//button[@class='btn btn-primary ']");

    public static final Target BTN_NO_ENCUESTA= Target.the("boton no hacer encuesta").locatedBy("//button[@id='kplDeclineButton']");
    public static final Target BTN_MI_CUENTA= Target.the("boton ingresar a mi cuenta").locatedBy("//button[@id='micuenta_btn']");



    public static final Target BTN_MIS_PEDIDOS= Target.the("boton mis pedidos").locatedBy("//a[@title='Ver Mis pedidos anteriores']");


    public static final Target BTN_EDITAR_PEDIDOS= Target.the("boton editar pedidos").locatedBy("(//button[@id='micuenta_btn' and contains(text(), 'Ver opciones')])[1]");

    public static final Target BTN_CANCELAR_PEDIDO= Target.the("boton cancelar pedido").locatedBy("//a[@ng-click='selectOrder2Cancel(pedido);']");

    public static final Target BTN_ACEPTAR_CANCELACION= Target.the("boton aceptar cancelar mi pedido").locatedBy("//a[@ng-click='cancelOrder();']");

}
