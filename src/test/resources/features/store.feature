Feature: Product - Store

  Scenario: Realizar el login - Store

    Given estoy en la página de la tienda
    When doy click en la opción iniciar sesión
    And doy click en el link "Cree una aquí"
    And lleno los campos del formulario para el registro
    And doy click en el botón guardar
    Then debería visualizar mi usuario logeado en la pantalla