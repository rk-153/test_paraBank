package tests;

import org.testng.annotations.Test;
import pages.HomePage;

public class HomePageTest extends BaseTest{

    @Test
    public void homePage()
    {
        //Create homePage object with driver using BaseTest

        HomePage homePage = new HomePage(driver);

        //Perform Actions

        homePage.click_adminPage();
        homePage.clickNewOnlineBillPay();
        homePage.click_aboutUs();
        homePage.click_accountHistory();
        homePage.click_billPay();
        homePage.click_checkBalances();
        homePage.click_locations();
        homePage.click_makeDeposits();
        homePage.clickNewOnlineBillPay();
        homePage.click_services();
        homePage.click_locations();
        homePage.click_billPay();
        homePage.click_accountHistory();
        homePage.click_transferFunds();
        homePage.clickNewOnlineAccountTransfers();
        homePage.clicktransfer_Funds();
        homePage.clickParaBankIsNowReOpened();
        homePage.click_withdrawFunds();


    }



}
