package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.UserRegistration;

public class UserRegistrationTest extends BaseTest{

    @Test (priority = 1)
    public void userRegistration()
    {
        //Create userRegistration object with driver from BaseTest

        UserRegistration userRegistration = new UserRegistration(driver);

        //Perform userRegistration

        userRegistration.clickNewRegister();
        userRegistration.enterFirstName("Raj");
        userRegistration.enterLastName("Kumar");
        userRegistration.enterCity("Hyderabad");
        userRegistration.enterState("Telangana");
        userRegistration.enterStreet("Hyderabad");
        userRegistration.enterSsn("0001234567");
        userRegistration.enterPhoneNumber("9123456789");
        userRegistration.enterUserName("raj");
        userRegistration.enterPassword("123raj123");
        userRegistration.enterRPassword("123raj123");
        userRegistration.enterZipcode("503217");
        userRegistration.clickRegister();

        // ✅ Assertion: Verify registration success
        String actualTitle = driver.getTitle();
        Assert.assertTrue(actualTitle.contains("ParaBank"),
                "Registration failed! Expected title to contain 'ParaBank' but got: " + actualTitle);

        // Or check for a welcome message on the page
        String welcomeMessage = driver.findElement(
                By.xpath("//h1[contains(text(),'Welcome')]")
        ).getText();
        Assert.assertTrue(welcomeMessage.contains("Welcome"),
                "Registration failed! Expected welcome message but got: " + welcomeMessage);


    }

}
