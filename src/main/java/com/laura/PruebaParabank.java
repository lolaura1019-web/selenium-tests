package com.laura;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class PruebaParabank {

    public static void main(String[] args) throws InterruptedException {

        // Crear el navegador (Chrome)
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Ir a la página principal
        driver.get("https://parabank.parasoft.com/parabank/index.htm");

        // ===========================================
        // CP01 - REGISTRO EXITOSO DE USUARIO
        // ===========================================

        driver.findElement(By.linkText("Register")).click();
        Thread.sleep(3000);

        driver.findElement(By.id("customer.firstName")).sendKeys("Laura");
        driver.findElement(By.id("customer.lastName")).sendKeys("Lopez");
        driver.findElement(By.id("customer.address.street")).sendKeys("Calle 123");
        driver.findElement(By.id("customer.address.city")).sendKeys("Bogota");
        driver.findElement(By.id("customer.address.state")).sendKeys("Cundinamarca");
        driver.findElement(By.id("customer.address.zipCode")).sendKeys("110111");
        driver.findElement(By.id("customer.phoneNumber")).sendKeys("3001112222");
        driver.findElement(By.id("customer.ssn")).sendKeys("12345");

        // Usuario único
        String username = "laura" + System.currentTimeMillis();
        String password = "12345";

        driver.findElement(By.id("customer.username")).sendKeys(username);
        driver.findElement(By.id("customer.password")).sendKeys(password);
        driver.findElement(By.id("repeatedPassword")).sendKeys(password);

        driver.findElement(By.cssSelector("input[value='Register']")).click();
        Thread.sleep(4000);

        System.out.println("CP01 - Registro exitoso con usuario: " + username);

        // ===========================================
        // CP02 - LOGIN EXITOSO
        // ===========================================

        driver.findElement(By.linkText("Log Out")).click();
        Thread.sleep(4000);

        driver.findElement(By.name("username")).sendKeys(username);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.cssSelector("input[type='submit']")).click();
        Thread.sleep(3000);

        System.out.println("CP02 - Login exitoso con el usuario registrado.");

        // ===========================================
        // CP03 - LOGIN CON CREDENCIALES INCORRECTAS
        // ===========================================

        driver.findElement(By.linkText("Log Out")).click();
        Thread.sleep(4000);

        // Intento de login con contraseña incorrecta
        driver.findElement(By.name("username")).sendKeys(username);
        driver.findElement(By.name("password")).sendKeys("claveIncorrecta123");
        driver.findElement(By.cssSelector("input[type='submit']")).click();
        Thread.sleep(4000);

        // ===========================================
        // CP04 - APERTURA DE NUEVA CUENTA
        // ===========================================

        driver.findElement(By.linkText("Open New Account")).click();
        Thread.sleep(3000);

        Select tipoCuenta = new Select(driver.findElement(By.id("type")));
        tipoCuenta.selectByVisibleText("SAVINGS");

        Select cuentaOrigen = new Select(driver.findElement(By.id("fromAccountId")));
        cuentaOrigen.selectByIndex(0);

        driver.findElement(By.cssSelector("input[value='Open New Account']")).click();
        Thread.sleep(4000);

        System.out.println("CP04 - Apertura de nueva cuenta ejecutada.");

        // ===========================================
        // CP05 - TRANSFERENCIA DE FONDOS ENTRE CUENTAS
        // ===========================================

        driver.findElement(By.linkText("Transfer Funds")).click();
        Thread.sleep(3000);

        driver.findElement(By.id("amount")).sendKeys("50000");

        Select desde = new Select(driver.findElement(By.id("fromAccountId")));
        desde.selectByIndex(0);

        Select hasta = new Select(driver.findElement(By.id("toAccountId")));
        hasta.selectByIndex(1); // segunda cuenta (la nueva)

        driver.findElement(By.cssSelector("input[value='Transfer']")).click();
        Thread.sleep(4000);

        System.out.println("CP05 - Transferencia de fondos ejecutada.");

        // ===========================================
        // CR01 - PRUEBA DE REGRESIÓN: LOGIN DESPUÉS
        //        DE LAS OPERACIONES
        // ===========================================

        driver.findElement(By.linkText("Log Out")).click();
        Thread.sleep(3000);

        driver.findElement(By.name("username")).sendKeys(username);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.cssSelector("input[type='submit']")).click();
        Thread.sleep(4000);

        System.out.println("CR01 - Login de regresión después de abrir cuenta y transferir ejecutado correctamente.");

        // Cerrar el navegador
        driver.quit();

        System.out.println("Flujo completo finalizado.");
    }
}
