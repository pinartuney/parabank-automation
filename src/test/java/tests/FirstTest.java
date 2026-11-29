package tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FirstTest {
    //Parabank sitesini aç.
    @Test
    void openparabank(){
        WebDriver driver = new ChromeDriver();
       driver.get("https://parabank.parasoft.com/parabank/index.htm");
        System.out.println("sayfa başlıgı: "+driver.getTitle());
        assertEquals("ParaBank | Welcome | Online Banking", driver.getTitle());
        driver.quit();



    }
}
