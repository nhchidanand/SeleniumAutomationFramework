package testCases;


import org.testng.annotations.Test;
import pageActions.RegistrationPageAction;
import testBase.BaseClass;
import utilities.RandomUsernameGenerator;


public class RegistrationTest extends BaseClass {

    @Test
    public void registrationTest() throws Exception {
        try {
            startLogger("RegistrationTest");
            RegistrationPageAction registration = new RegistrationPageAction();
            String password = RandomUsernameGenerator.generatePassword();
            registration.fillRegistrationForm("jsankar12@gmail.com", "9600400312", "BDC14", password
            );
            logger.info("Filled the details");
            extentScreenshot("regPassed");
            registration.submitForm();
            logger.info("Submitted the details");
        } catch (Exception e) {
            logger.info("Testcase failed");
            extentScreenshot("regFailed");
            throw new RuntimeException(e);
        }
    }
}
