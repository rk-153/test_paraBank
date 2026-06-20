package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;

    //Locators

    private By username  = By.className("input");
    private By password  = By.name("password");
    private By click     = By.xpath("//input[@type='submit']");

    //Constructor

    public LoginPage (WebDriver driver)
    {
        this.driver = driver;
    }

    //Actions

    public void enterUsername(String userName)
    {
        driver.findElement(username).sendKeys(userName);
    }

    public void enterpassword (String passWord)
    {
        driver.findElement(password).sendKeys(passWord);
    }

    public void setClick()
    {
        driver.findElement(click).click();
    }




}
