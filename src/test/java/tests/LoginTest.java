package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test(priority = 2)
    public void login()
    {
        //Create LoginPage Object with driver from basetest

        LoginPage loginPage = new LoginPage(driver);

        //perform login using given credentials

        loginPage.enterUsername("raj");
        loginPage.enterpassword("123raj123");
        loginPage.setClick();

        //Asseration

        String title = driver.getTitle();
        System.out.println(title);

        Assert.assertTrue(title.contains("ParaBank"),
                "Expected title to contain 'ParaBank' but got: " + title);
    }

}
