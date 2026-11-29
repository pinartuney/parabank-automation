package tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import  static org.junit.jupiter.api.Assertions.assertTrue;

public class SecondTest {
    @Test
    void invalidLoginShowsError() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://parabank.parasoft.com/parabank/index.htm");

        driver.findElement(By.name("username")).sendKeys("yanlisKullanici");
        driver.findElement(By.name("password")).sendKeys("yanlisSifre");
        driver.findElement(By.cssSelector("input[value='Log In']")).click();

        String hataMesaji = driver.findElement(By.className("error")).getText();
        System.out.println("Hata:"+hataMesaji);
        assertTrue(hataMesaji.contains("error"));


        driver.quit();

    }}