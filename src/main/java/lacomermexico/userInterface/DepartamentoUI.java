package lacomermexico.userInterface;

import net.serenitybdd.screenplay.targets.Target;

public class DepartamentoUI {


    public static final Target BTN_ACEPTAR = Target.the("boton aceptar entrega").locatedBy("//button[@ng-click='tipoEntrega()']");

    public static final Target BTN_CONTINUAR = Target.the("boton continuar").locatedBy("//button[@id='btn1DesktopContinuar']");
    public static final Target BTN_EN_OTRO_MOMENTO = Target.the("boton en otro momento validar celular").locatedBy("(//input[@ng-click='cancel();'])[1]");

    public static final Target BTN_FECHA = Target.the("boton fecha de entreg").locatedBy("(//div[@class='horario_row ng-scope'][12]//div[@ng-show='horario.disponible' and contains(text(), 'GRATIS')])[5]");

    public static final Target BTN_ACEPTAR_FECHA = Target.the("boton aceptar fecha de entrega").locatedBy("//button[@ng-click=\"validaCambioDia();\"='validaCambioDia();r']");

    public static final Target BTN_CONTINUAR_B = Target.the("boton continuar").locatedBy("//button[@id='btnContinuarMon']");

    public static final Target BTN_CONTRA_ENTREGA = Target.the("boton contra entrega").locatedBy("(//div[@class='col-xs-6 col-sm-3 btn_circle_item m-0'])[1]");
    public static final Target BTN_EFECTIVO = Target.the("boton metodo efectivo").locatedBy("//div[contains(text(),'Efectivo')]");
    public static final Target BTN_CONTINUAR_PAGO = Target.the("boton continuar con el pago").locatedBy("(//a[@ng-click='checkoutData.idWizardPasoSel=5; sendCheckoutDataInsession(); goDetalle();'])");
    public static final Target BTN_CONFIRMAR_PEDIDO = Target.the("boton confirmar pedido").locatedBy("//button[@id='confirmPaymentButton']");

    public static final Target BTN_IMPRIMIR = Target.the("boton imprimir").locatedBy("//button[@class='btn btn-secondary']");


}