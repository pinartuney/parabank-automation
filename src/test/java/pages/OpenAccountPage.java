package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OpenAccountPage {


    private WebDriver driver;
    private WebDriverWait wait;


    public OpenAccountPage(WebDriver driver){
        this.driver = driver;
        this.wait =new WebDriverWait(driver, Duration.ofSeconds(10));


    }
    // Yeni hesap açma ve yeni hesabı  numarasını döndürür.
    public String openAccount(String accountType) {
        driver.findElement(By.linkText("Open New Account")).click();

        WebElement turListesi = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("type")));
        new Select(turListesi).selectByVisibleText(accountType);


        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                By.cssSelector("#fromAccountId option"),0));

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("input[value='Open New Account']"))).click();

       try {
           wait.until(ExpectedConditions.visibilityOfElementLocated(
                   By.xpath("//h1[contains(text(), 'Account Opened')]")));

       } catch (TimeoutException e){
           System.out.println("HESAP AÇMA SAYFASI: " + driver.findElement(By.tagName("body")).getText());
           throw e;
       }

        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("newAccountId"))).getText();


    }

}
