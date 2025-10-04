

Feature: Compra pagina La comer

  @LaComer
  Scenario Outline: Compra exitosa
    Given que el usuario se encuentre en la pagina web '<url>'
    When  realice la compra
      | correo   | clave   | departamento   | clase   | articulo   |
      | <correo> | <clave> | <departamento> | <clase> | <articulo> |
    Then   visualizara un mensaje de compra exitosa
    Examples:
      | url                                                               | correo                   | clave    | departamento | clase | articulo |
##@externaldata@parametros/DatosLaComerMexico.xlsx@Compras
   |https://www.lacomer.com.mx/lacomer/#!/home?succId=287&succFmt=100   |juanespuertago@gmail.com   |12345ABCD   |Farmacia   |Dolor   |Paracetamol|

