package lacomermexico.userInterface;

import net.serenitybdd.screenplay.targets.Target;

public class HomeUI {
    public static final Target BTN_DEPARTAMENTO = Target.the("boton departamento").locatedBy("//p[@class='ng-binding']//following::h3[text()='{0}']");

    public static final Target BTN_CLASE_ARTICULO = Target.the("boton clase de producto").locatedBy("//div[@ng-repeat='hijo in pasillo.subagrupaciones']//following::a[contains(text(),'{0}')]");

    public static final Target BTN_ARTICULO = Target.the("boton articulo").locatedBy("(//div[@class='text-center']//following::strong[contains(text(),'{0}')])[1]");

    public static final Target BTN_VALOR= Target.the("boton valor cantidad").locatedBy("//button[@id='addShopCartDetail']");

    public static final Target BTN_SOLICITAR= Target.the("boton solicitar ").locatedBy("//button[@ng-click='closeModal();']");

    public static final Target BTN_CARRITO = Target.the("boton ir a carrito").locatedBy("//img[@id='carritoH']");

    public static final Target BTN_RECOGER_TIENDA= Target.the("boton recoger tienda").locatedBy("//button[@class='btn btn-primary-outline btn-store-pickup m-0']");

    public static final Target TXT_CORREO= Target.the("boton correo").locatedBy("//input[@id='login-user']");

    public static final Target TXT_CLAVE= Target.the("boton clave").locatedBy("//input[@id='login-password']");

    public static final Target BTN_ENTRAR= Target.the("boton entrar").locatedBy("//a[@ng-click='validateLogin();']");

}
