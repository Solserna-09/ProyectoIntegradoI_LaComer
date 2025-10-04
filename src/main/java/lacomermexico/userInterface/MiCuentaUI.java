package lacomermexico.userInterface;

import net.serenitybdd.screenplay.targets.Target;

public class MiCuentaUI {
    public static final Target BTN_SALIR= Target.the("boton salir").locatedBy("//a[@ng-click='modalLogout();']");


    public static final Target BTN_ACEPTAR_SALIR= Target.the("boton aceptar cerrar sesion").locatedBy("//input[@name='submit']");


    public static final Target BTN_ACEPTAR_TERMINOS= Target.the("boton aceptar terminos").locatedBy("//button[@class='btn btn-primary']");



}
