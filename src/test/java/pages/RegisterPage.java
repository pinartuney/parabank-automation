package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.ConfigReader;

public class RegisterPage {

    private WebDriver driver;

    public  RegisterPage(WebDriver driver){
        this.driver= driver;

    }
    public void  open(){
        driver.get(ConfigReader.get("base.url")+"/register.htm");

    }
    public void register(String username) {
        driver.findElement(By.id("customer.firstName")).sendKeys("Test");
        driver.findElement(By.id("customer.lastName")).sendKeys("Kullanici");
        driver.findElement(By.id("customer.address.street")).sendKeys("Test Sokak 1");
        driver.findElement(By.id("customer.address.city")).sendKeys("İstanbul");
        driver.findElement(By.id("customer.address.state")).sendKeys("İstanbul");
        driver.findElement(By.id("customer.address.zipCode")).sendKeys("34000");
        driver.findElement(By.id("customer.phoneNumber")).sendKeys("1235432674");
        driver.findElement(By.id("customer.ssn")).sendKeys("123-54-6786");
        driver.findElement(By.id("customer.username")).sendKeys(username);
        driver.findElement(By.id("customer.password")).sendKeys("Test1234");
        driver.findElement(By.id("repeatedPassword")).sendKeys("Test1234");
        driver.findElement(By.cssSelector("input[value='Register']")).click();


    }

}
