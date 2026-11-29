package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.math.BigDecimal;
import java.time.Duration;

public class AccountsOverviewPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public AccountsOverviewPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    //Tablodaki ilk hesap numarası (Total satırında bağlantı olmadığı için karışmaz)
    public String getFirstAccountNumber(){
        return driver.findElement(By.cssSelector("#accountTable tbody tr td a")).getText();
    }

    public BigDecimal getBalance(String accountNumber){
        String yazi = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//table[@id='accountTable']//tr[td/a[text()='" + accountNumber + "']]/td[2]")))
                .getText();
        return new BigDecimal(yazi.replace("$","").replace(",",""));
    }

    public void open(){
        driver.findElement(By.linkText("Accounts Overview")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("#accountTable tbody tr td a")));
    }
}
