package pageActions;


import pageObjects.RegistrationPage;
import testBase.BaseClass;

import static testBase.BaseClass.type;

public class RegistrationPageAction extends BaseClass {
    private RegistrationPage registrationPage;

    public void fillRegistrationForm( String email, String phone, String address, String password) throws InterruptedException {
        registrationPage = new RegistrationPage(driver);
        type(registrationPage.firstName, getEnvDetail("firstName"));
        type(registrationPage.lastName, getEnvDetail("lastName"));
        type(registrationPage.email, email);
        type(registrationPage.address, address);
        type(registrationPage.phoneNumber, phone);
        click(registrationPage.gender);
        click(registrationPage.hobbies);
        click(registrationPage.languageDD);
        click(registrationPage.languageValue);
        selectDropdown(registrationPage.skills, "text", "AutoCAD");

        // Handle country dropdown
        click(registrationPage.countryDD);
        type(registrationPage.countrySearch, "India");
        click(registrationPage.selectCountry);

        selectDropdown(registrationPage.year, "value", "1991");
        selectDropdown(registrationPage.month, "text", "August");
        selectDropdown(registrationPage.dateSelect, "index", "7");

        type(registrationPage.firstPwd, password);
        type(registrationPage.secondPwd, password);
    }

    public void submitForm() {
        click(registrationPage.submitButton);
    }
}
