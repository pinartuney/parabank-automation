package tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.RegisterPage;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegisterTest {

    @Test
    void registerNewUser() {
        String username = "user" + System.currentTimeMillis();

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open();
        registerPage.register(username);

        WebElement baslik = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h1.title")));
        assertTrue(baslik.getText().contains(username));

        driver.quit();

    }
}








 /*
    @Test
    void registerNewUser()  {
        WebDriver driver = new ChromeDriver();
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        driver.findElement(By.linkText("Register")).click();
        driver.findElement(By.name("customer.firstName")).sendKeys("Yagmur");
        driver.findElement(By.name("customer.lastName")).sendKeys("Yıldızlı");
        driver.findElement(By.name("customer.address.street")).sendKeys("Gönyeli Sokak");
        driver.findElement(By.name("customer.address.city")).sendKeys("İstanbul");
        driver.findElement(By.id("customer.address.state")).sendKeys("İstanbul");
        driver.findElement(By.id("customer.address.zipCode")).sendKeys("34000");
        driver.findElement(By.id("customer.phoneNumber")).sendKeys("01112123121");
        driver.findElement(By.id("customer.ssn")).sendKeys("000-00-0000");
        driver.findElement(By.name("customer.username")).sendKeys("YagmurŞanlı");
        driver.findElement(By.id("customer.password")).sendKeys("12345");
        driver.findElement(By.id("repeatedPassword")).sendKeys("12345");
        driver.findElement(By.cssSelector("input[value='Register']")).click();

        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement SayfaYazisi = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h1.title")));
        assertTrue(SayfaYazisi.getText().contains("YagmurŞanlı"));
        driver.quit();

    } */




