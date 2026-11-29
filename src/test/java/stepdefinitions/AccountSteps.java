package stepdefinitions;

import context.TestContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.OpenAccountPage;

import static org.junit.jupiter.api.Assertions.assertFalse;

public class AccountSteps {
    private final TestContext context;
    public AccountSteps(TestContext context){
        this.context = context;
    }
    @When("the user opens a new {string} account")
    public void theUserOpensANewAccount(String accountType){
        OpenAccountPage openAccuontPage = new OpenAccountPage(context.getDriver());
        String accountNumber = openAccuontPage.openAccount(accountType);
        context.setLastAccountNumber(accountNumber);
    }

    @Then("a new account number is displayed")
    public void aNewAccountNumberIsDisplayed(){
        String accountNumber = context.getLastAccountNumber();
        System.out.println("Yeni hesap numarası: " + accountNumber );
        assertFalse(accountNumber.isEmpty());
    }
}
