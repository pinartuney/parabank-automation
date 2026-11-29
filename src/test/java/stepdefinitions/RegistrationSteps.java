package stepdefinitions;

import context.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.RegisterPage;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegistrationSteps {

    private final TestContext context;
    private RegisterPage registerPage;

   // private WebDriver driver;
  //  private RegisterPage registerPage;
   //private String username;

    public RegistrationSteps(TestContext context){
        this.context = context;
    }

    @Given("the user is on the registration page")
    public void theUserIsOnTheRegistrationPage(){

        registerPage = new RegisterPage(context.getDriver());
        registerPage.open();

        //driver =new ChromeDriver();
       // registerPage =new RegisterPage(driver);
      //  registerPage.open();


    }
    /*
    @When("the user registers with a new unique username")
    public void theUserRegistersWithANewUniqueUsername(){
        username="user" +System.currentTimeMillis();
        registerPage.register(username);

    }

     */

    @When("the user registers with a new unique username")
    public void the_user_registers_with_a_new_unique_username() {

        context.setUsername("user" + System.currentTimeMillis());
        registerPage.register(context.getUsername());

      //  username="user" +System.currentTimeMillis();
      //  registerPage.register(username);

    }



    @Then("the welcome message contains the username")
    public void theWelcomeMessageContainsTheUsername() {

        WebDriverWait wait = new WebDriverWait(context.getDriver(), Duration.ofSeconds(10));
        WebElement baslik = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h1[contains(text(),'" + context.getUsername() + "')]")));
        assertTrue(baslik.getText().contains(context.getUsername()));

        /*
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement baslik = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[contains(text(),'" + username +"')]")));
        System.out.println("Başlık: "+ baslik.getText());
        assertTrue(baslik.getText().contains(username));

         */

    }

    /*
      @After
    public void tearDown(){
        if (driver != null){
            driver.quit();

        }

     */
}




