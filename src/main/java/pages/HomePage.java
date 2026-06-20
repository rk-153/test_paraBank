package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    private WebDriver driver;

    //Constructor

    public HomePage(WebDriver driver)
    {
        this.driver = driver;
    }

    //Locators

    private  By aboutUs  = By.linkText("About Us");
    private  By services = By.linkText("Services");
    private  By products = By.linkText("Products");
    private  By locations = By.linkText("Locations");
    private  By adminPage = By.linkText("Admin Page");

    //ATM Services

    private  By withdrawFunds = By.linkText("Withdraw Funds");
    private  By transferFunds = By.linkText("Transfer Funds");
    private  By checkBalances = By.linkText("Check Balances");
    private  By makeDeposits  = By.linkText("Make Deposits");

    //Online Services

    private By billPay  = By.linkText("Bill Pay");
    private By accountHistory = By.linkText("Account History");
    private By transfer_Funds = By.linkText("Transfer Funds");


    //LatestNews

    private By ParaBankIsNowReOpened = By.linkText("ParaBank Is Now Re-Opened");
    private By NewOnlineBillPay = By.linkText("New! Online Bill Pay");
    private By NewOnlineAccountTransfers = By.linkText("New! Online Account Transfers");


    //Actions

    public void click_aboutUs()
    {
        driver.findElement(aboutUs).click();
        driver.navigate().back();
    }
    public void click_services()
    {
        driver.findElement(services).click();
        driver.navigate().back();
    }

    public void click_products()
    {
        driver.findElement(products).click();
        driver.navigate().back();
    }


    public void click_locations()
    {
        driver.findElement(locations).click();
        driver.navigate().back();
    }


    public void click_adminPage()
    {
        driver.findElement(adminPage).click();
        driver.navigate().back();
    }


    public void click_withdrawFunds()
    {
        driver.findElement(withdrawFunds).click();
        driver.navigate().back();
    }


    public void click_transferFunds()
    {
        driver.findElement(transferFunds).click();
        driver.navigate().back();
    }


    public void click_checkBalances()
    {
        driver.findElement(checkBalances).click();
        driver.navigate().back();
    }


    public void click_makeDeposits()
    {
        driver.findElement(makeDeposits).click();
        driver.navigate().back();
    }


    public void click_billPay()
    {
        driver.findElement(billPay).click();
        driver.navigate().back();
    }

    public void click_accountHistory()
    {
        driver.findElement(accountHistory).click();
        driver.navigate().back();
    }


    public void clicktransfer_Funds()
    {
        driver.findElement(transfer_Funds).click();
        driver.navigate().back();
    }

    public void clickParaBankIsNowReOpened()
    {
        driver.findElement(ParaBankIsNowReOpened).click();
        driver.navigate().back();
    }

    public void clickNewOnlineBillPay()
    {
        driver.findElement(NewOnlineBillPay).click();
        driver.navigate().back();
    }

    public void clickNewOnlineAccountTransfers()
    {
        driver.findElement(NewOnlineAccountTransfers).click();
        driver.navigate().back();
    }

}
