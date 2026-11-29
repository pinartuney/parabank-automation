package context;

import org.openqa.selenium.WebDriver;

public class TestContext {

    private WebDriver driver;
    private String username;

    public WebDriver getDriver(){
        return driver;
    }

    public void setDriver(WebDriver driver){
        this.driver = driver;
    }

    public String getUsername(){
        return username;
    }

    public void setUsername(String username){
        this.username = username;
    }

    private String lastAccountNumber;

    public String getLastAccountNumber(){
        return lastAccountNumber;
    }

    public void setLastAccountNumber(String lastAccountNumber){
        this.lastAccountNumber = lastAccountNumber;
    }

    private String firstAccountNumber;
    private java.math.BigDecimal firstBalanceBefore;
    private java.math.BigDecimal secondBalanceBefore;

    public String getFirstAccountNumber(){return firstAccountNumber;}
    public void setFirstAccountNumber(String v) { this.firstAccountNumber =v; }

    public java.math.BigDecimal getFirstBalanceBefore() { return firstBalanceBefore; }
    public void setFirstBalanceBefore(java.math.BigDecimal v) { this.firstBalanceBefore = v; }

    public java.math.BigDecimal getSecondBalanceBefore() { return secondBalanceBefore; }
    public void setSecondBalanceBefore(java.math.BigDecimal v) {this.secondBalanceBefore = v; }

}
