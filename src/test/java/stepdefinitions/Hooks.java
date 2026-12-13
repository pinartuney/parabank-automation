package stepdefinitions;

import context.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import utils.ConfigReader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Hooks {
    private final TestContext context;

    public Hooks(TestContext context){
        this.context = context;
    }

    @Before
    public void setUp(){
        ChromeOptions options = new ChromeOptions();
        if (Boolean.parseBoolean(ConfigReader.get("headless"))) {
            options.addArguments("--headless=new", "--window-size=1920,1080");
        }
        context.setDriver(new ChromeDriver(options));
    }

    @After
    public void tearDown(Scenario scenario){
        WebDriver driver = context.getDriver();
        if (driver != null){
            if(scenario.isFailed()){
                byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(png, "image/png", scenario.getName());
                try{
                    Path klasor = Path.of("target","screenshots");
                    Files.createDirectories(klasor);
                    String ad = scenario.getName().replaceAll("[^a-zA-Z0-9]","_")
                            + "_" + System.currentTimeMillis() + ".png";
                    Files.write(klasor.resolve(ad),png);
                }catch (IOException e) {
                    System.out.println("Ekran görüntüsü kaydedilemedi: " + e.getMessage());
                }
            }

            driver.quit();
        }

    }
}
