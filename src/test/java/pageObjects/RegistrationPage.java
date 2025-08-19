package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class RegistrationPage {

    WebDriver driver;
    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//*[@placeholder='First Name']")
    public WebElement firstName;

    @FindBy(xpath = "//*[@placeholder='Last Name']")
    public WebElement lastName;

    @FindBy(xpath = "//*[@ng-model='Adress']")
    public WebElement address;

    @FindBy(xpath = "//*[@type='email']")
    public WebElement email;

    @FindBy(xpath = "//*[@type='tel']")
    public WebElement phoneNumber;

    @FindBy(xpath = "//*[@value='Male']")
    public WebElement gender;

    @FindBy(xpath = "//*[@value='Cricket']")
    public WebElement hobbies;

    @FindBy(xpath = "//*[@id='msdd']")
    public WebElement languageDD;

    @FindBy(xpath = "//*[text()='English']")
    public WebElement languageValue;

    @FindBy(xpath = "//*[@id='Skills']")
    public WebElement skills;

    @FindBy(xpath = "//*[@aria-labelledby='select2-country-container']")
    public WebElement countryDD;

    @FindBy(xpath = "//*[@type='search']")
    public WebElement countrySearch;

    @FindBy(xpath = "//li[text()='India']")
    public WebElement selectCountry;

    @FindBy(xpath = "//*[@id='yearbox']")
    public WebElement year;

    @FindBy(xpath = "//*[@ng-model='monthbox']")
    public WebElement month;

    @FindBy(xpath = "//*[@id='daybox']")
    public WebElement dateSelect;

    @FindBy(xpath = "//*[@id='firstpassword']")
    public WebElement firstPwd;

    @FindBy(xpath = "//*[@id='secondpassword']")
    public WebElement secondPwd;

    @FindBy(xpath = "//*[@id='submitbtn']")
    public WebElement submitButton;

    @FindBy(how= How.ID,using="submitbtn")
    WebElement submButton;
}
