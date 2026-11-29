package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TransferPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public TransferPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void transfer(String fromAccount, String toAccount, String amount){
        driver.findElement(By.linkText("Transfer Funds")).click();

        WebElement tutar = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("amount")));
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                By.cssSelector("#fromAccountId option"),0));

        tutar.sendKeys(amount);
        new Select(driver.findElement(By.id("fromAccountId"))).selectByValue(fromAccount);
        new Select(driver.findElement(By.id("toAccountId"))).selectByValue(toAccount);

        driver.findElement(By.cssSelector("input[value='Transfer']")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h1[contains(text(), 'Transfer Complete')]")));

    }
}
