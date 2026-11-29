package stepdefinitions;

import context.TestContext;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.AccountsOverviewPage;
import pages.TransferPage;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TransferSteps {
    private final TestContext context;

    public TransferSteps(TestContext context){
        this.context = context;
    }

    @And("the user notes the balances of both accounts")
    public void theUserNotesTheBalancesOfBothAccounts(){
       AccountsOverviewPage overview = new AccountsOverviewPage(context.getDriver());
       overview.open();

       String first = overview.getFirstAccountNumber();
       context.setFirstAccountNumber(first);
       context.setFirstBalanceBefore(overview.getBalance(first));
       context.setSecondBalanceBefore(overview.getBalance(context.getLastAccountNumber()));
    }

    @When("the user transfers {string} from the first account to the second account")
    public void theUserTransfers(String amount){
        new TransferPage(context.getDriver()).transfer(
                context.getFirstAccountNumber(), context.getLastAccountNumber(), amount);
    }

    @Then("the first account balance decreased by {string}")
    public void theFirstAccountBalanceDecreasedBy(String amount){
        AccountsOverviewPage overview = new AccountsOverviewPage(context.getDriver());
        overview.open();
        BigDecimal expected = context.getFirstBalanceBefore().subtract(new BigDecimal(amount));
        BigDecimal actual = overview.getBalance(context.getFirstAccountNumber());
        assertEquals(0, expected.compareTo(actual), "Beklenen: " + expected + "Gerçek: " + actual);
    }

    @Then("the second account balance increased by {string}")
    public void theSecondAccountBalanceIncreasedBy(String amount) {
        AccountsOverviewPage overview = new AccountsOverviewPage(context.getDriver());
        overview.open();
        BigDecimal expected = context.getSecondBalanceBefore().add(new BigDecimal(amount));
        BigDecimal actual = overview.getBalance(context.getLastAccountNumber());
        assertEquals(0, expected.compareTo(actual), "Beklenen: " + expected + " Gerçek: " + actual);
    }
}
