package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class UserRegistration {
    private WebDriver driver;

    //Locators


    private By register = By.linkText("Register");
    private By fname =  By.id("customer.firstName");
    private By lname =  By.id("customer.lastName");
    private By street = By.id("customer.address.street");
    private By city   = By.id("customer.address.city");
    private By state  = By.id("customer.address.state");
    private By zipcode = By.id("customer.address.zipCode");
    private By phonenumber = By.id("customer.phoneNumber");
    private By ssn  = By.id("customer.ssn");
    private By username = By.id("customer.username");
    private By password = By.id("customer.password");
    private By rpassword = By.id("repeatedPassword");
    private By click =  By.xpath("//input[@value='Register']");

    //Constructor

    public UserRegistration (WebDriver driver)
    {
        this.driver = driver;
    }


    //Actions

    public void clickNewRegister()
    {
        driver.findElement(register).click();
    }

    public  void enterFirstName (String fName)
    {
        driver.findElement(fname).sendKeys(fName);
    }
    public void enterLastName (String lName)
    {
        driver.findElement(lname).sendKeys(lName);
    }
    public void enterStreet(String Street)
    {
        driver.findElement(street).sendKeys(Street);
    }
    public void enterCity(String City)
    {
        driver.findElement(city).sendKeys(City);
    }
    public void enterState(String State)
    {
        driver.findElement(state).sendKeys(State);

    }
    public void enterZipcode(String zipCode)
    {
        driver.findElement(zipcode).sendKeys(zipCode);
    }

    public void enterPhoneNumber(String phoneNumber)
    {
        driver.findElement(phonenumber).sendKeys(phoneNumber);
    }

    public void enterSsn (String Ssn)
    {
        driver.findElement(ssn).sendKeys(Ssn);
    }

    public void enterUserName (String userName)
    {
        driver.findElement(username).sendKeys(userName);
    }
    public void enterPassword (String passWord)
    {
        driver.findElement(password).sendKeys(passWord);
    }

    public void enterRPassword(String Rpassword)
    {
        driver.findElement(rpassword).sendKeys(Rpassword);
    }

    public void clickRegister()
    {
        driver.findElement(click).click();
    }




    /*
    driver.findElement(By.id("customer.lastName")).sendKeys("kumar");
    driver.findElement(By.id("customer.address.street")).sendKeys("Hyderabad");
    driver.findElement(By.id("customer.address.city")).sendKeys("Hyderabad");
    driver.findElement(By.id("customer.address.state")).sendKeys("Telangana");
    driver.findElement((By.id("customer.address.zipCode"))).sendKeys("503217");
    driver.findElement(By.id("customer.phoneNumber")).sendKeys("1234567891");
    driver.findElement(By.id("customer.ssn")).sendKeys("0001234567");
   */

}

