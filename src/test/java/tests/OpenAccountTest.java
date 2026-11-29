package tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.OpenAccountPage;
import pages.RegisterPage;

import java.time.Duration;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class OpenAccountTest {

    @Test
            void openNewSavingsAccount(){
        String username="user" +System.currentTimeMillis();

        WebDriver driver=new ChromeDriver();
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));

        RegisterPage registerPage =new RegisterPage(driver);
        registerPage.open();
        registerPage.register(username);

        WebElement baslik=wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h1.title")));
        assertTrue(baslik.getText().contains(username));

        OpenAccountPage openAccuontPage = new OpenAccountPage(driver);
        Set<String> hesapNumaralari = new HashSet<>();

        for (int i = 1; i <=5 ; i++) {
            String hesapNo= openAccuontPage.openAccount("SAVINGS");
            System.out.println(i+" . hesap numarası: = " + hesapNo);
            assertTrue(hesapNumaralari.add(hesapNo),"Hesap numarası tekrar etti:" +hesapNo);

        }

        assertEquals(5, hesapNumaralari.size());

        driver.quit();

    }

}


      /*  driver.get("https://parabank.parasoft.com/parabank/index.htm");

        //1)Kayıt
        driver.findElement(By.linkText("Register")).click();
        driver.findElement(By.name("customer.firstName")).sendKeys("Sude");
        driver.findElement(By.name("customer.lastName")).sendKeys("Enver");
        driver.findElement(By.name("customer.address.street")).sendKeys("Atatürk Sokak");
        driver.findElement(By.name("customer.address.city")).sendKeys("Antalya");
        driver.findElement(By.id("customer.address.state")).sendKeys("Antalya");
        driver.findElement(By.id("customer.address.zipCode")).sendKeys("01000");
        driver.findElement(By.id("customer.phoneNumber")).sendKeys("03333333333");
        driver.findElement(By.id("customer.ssn")).sendKeys("080-80-0880");
        driver.findElement(By.name("customer.username")).sendKeys(username);
        driver.findElement(By.id("customer.password")).sendKeys("txt.56");
        driver.findElement(By.id("repeatedPassword")).sendKeys("txt.56");
        driver.findElement(By.cssSelector("input[value='Register']")).click();


        WebElement baslik = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h1.title")));
        assertTrue(baslik.getText().contains(username));
       // Set<String> hesapNumaralari =new HashSet<>();
      //  for (int i = 1; i <=5; i++) {
            //2) Hesap açma sayfasına git ve SAVINGS seç
          //  driver.findElement(By.linkText("Open New Account")).click();

           /* WebElement turListesi = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("type")));
            new Select(turListesi).selectByVisibleText("SAVINGS");

            wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                    By.cssSelector("#fromAccountId option"),0));

            wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("input[value='Open New Account']"))).click();

            //  driver.findElement(By.cssSelector("input[value='Open New Account']")).click();

            //3) Sonucu doğrula: başlıktaki yazının değişmesini bekle
            wait.until(ExpectedConditions.textToBePresentInElementLocated(
                    By.cssSelector("h1.title"),"Account Opened!"));

            String yeniHesapNo = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("newAccountId"))).getText();
            System.out.println(i + "hesap numarası:" + yeniHesapNo);

            assertTrue(hesapNumaralari.add(yeniHesapNo),"Hesap numarası tekrar etti:" + yeniHesapNo);

        }
        assertEquals(5,hesapNumaralari.size()); */

        //2) Hesap açma sayfasına git ve SAVINGS seç

        /*

        driver.findElement(By.linkText("Open New Account")).click();

        WebElement turListesi = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("type")));
        new Select(turListesi).selectByVisibleText("SAVINGS");

        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                By.cssSelector("#fromAccountId option"),0));

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("input[value='Open New Account']"))).click();

      //  driver.findElement(By.cssSelector("input[value='Open New Account']")).click();

        //3) Sonucu doğrula: başlıktaki yazının değişmesini bekle
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h1[contains(text(),'Account Opened')]")));

        WebElement hesapNo = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("newAccountId")));
        String yeniHesapNo = hesapNo.getText();
        System.out.println("Yeni Hesap Numarası:" + yeniHesapNo);
        assertFalse(yeniHesapNo.isEmpty());
        driver.quit();
*/
