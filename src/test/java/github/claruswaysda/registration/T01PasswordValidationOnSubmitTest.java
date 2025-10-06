package github.claruswaysda.registration;

import com.github.javafaker.Faker;
import org.testng.annotations.Test;
import pages.RegistrationPage;
import utilities.ConfigReader;
import utilities.Driver;

public class T01PasswordValidationOnSubmitTest {

    @Test
    public void test01() {//happy path
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        RegistrationPage registrationPage = new RegistrationPage();
        Faker faker = new Faker();
        registrationPage
                .UserRegisteation("123-43-5678",
                        faker.name().firstName(),
                        faker.name().lastName(),
                        2,faker.name().username(),
                        faker.internet().emailAddress())
                .enterCV("valid_cv.pdf")
                .enterPassword("Passwo12")
                .clickButton()
                .AssertFormSubmitSuccess();
        Driver.closeDriver();
    }

@Test
public void test02() {
    Driver.getDriver().get(ConfigReader.getProperty("url"));
    RegistrationPage registrationPage = new RegistrationPage();
    Faker faker = new Faker();
    registrationPage
            .UserRegisteation("123-43-5678",
                    faker.name().firstName(),
                    faker.name().lastName(),
                    2,faker.name().username(),
                    faker.internet().emailAddress())
            .enterCV("valid_cv.pdf")
            .enterPassword("Pass1")//lees than 8 whit
            .clickButton()
            .AssertPasswordEroorMasseg();
    Driver.closeDriver();
}

    @Test
    public void test03() {
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        RegistrationPage registrationPage = new RegistrationPage();
        Faker faker = new Faker();
        registrationPage
                .UserRegisteation("123-43-5678",
                        faker.name().firstName(),
                        faker.name().lastName(),
                        2,faker.name().username(),
                        faker.internet().emailAddress())
                .enterCV("valid_cv.pdf")
                .enterPassword("Pass123")//7  characters
                .clickButton()
                .AssertPasswordEroorMasseg();

        Driver.closeDriver();
    }

    @Test
    public void test04() {
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        RegistrationPage registrationPage = new RegistrationPage();
        Faker faker = new Faker();
        registrationPage
                .UserRegisteation("123-43-5678",
                        faker.name().firstName(),
                        faker.name().lastName(),
                        2,faker.name().username(),
                        faker.internet().emailAddress())
                .enterCV("valid_cv.pdf")
                .enterPassword("passwo12")//without  uppercase letter
                .clickButton()
                .AssertPasswordAlertMasseg();//without  uppercase letter diffrent alart upper
        Driver.closeDriver();
    }

    @Test
    public void test05() {
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        RegistrationPage registrationPage = new RegistrationPage();
        Faker faker = new Faker();
        registrationPage
                .UserRegisteation("123-43-5678",
                        faker.name().firstName(),
                        faker.name().lastName(),
                        2,faker.name().username(),
                        faker.internet().emailAddress())
                .enterCV("valid_cv.pdf")
                .enterPassword("PASSWO12")// many uppercase letter
                .clickButton()
                .AssertPasswordAlertMasseg();
        Driver.closeDriver();
    }


    @Test
    public void test06() {
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        RegistrationPage registrationPage = new RegistrationPage();
        Faker faker = new Faker();
        registrationPage
                .UserRegisteation("123-43-5678",
                        faker.name().firstName(),
                        faker.name().lastName(),
                        2,faker.name().username(),
                        faker.internet().emailAddress())
                .enterCV("valid_cv.pdf")
                .enterPassword("")// empty
                .clickButton()
                .AssertPasswordisEmpty();
        Driver.closeDriver();
    }


    @Test
    public void test07() {
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        RegistrationPage registrationPage = new RegistrationPage();
        Faker faker = new Faker();
        registrationPage
                .UserRegisteation("123-43-5678",
                        faker.name().firstName(),
                        faker.name().lastName(),
                        2,faker.name().username(),
                        faker.internet().emailAddress())
                .enterCV("valid_cv.pdf")
                .enterPassword("Passwo")// without digit
                .clickButton()
                .AssertPasswordEroorMasseg();
        Driver.closeDriver();
    }

    @Test
    public void test08() {
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        RegistrationPage registrationPage = new RegistrationPage();
        Faker faker = new Faker();
        registrationPage
                .UserRegisteation("123-43-5678",
                        faker.name().firstName(),
                        faker.name().lastName(),
                        2,faker.name().username(),
                        faker.internet().emailAddress())
                .enterCV("valid_cv.pdf")
                .enterPassword("Passwo2")// one digit and 7 letter
                .clickButton()
                .AssertPasswordEroorMasseg();
        Driver.closeDriver();
    }


    @Test
    public void test09() {
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        RegistrationPage registrationPage = new RegistrationPage();
        Faker faker = new Faker();
        registrationPage
                .UserRegisteation("123-43-5678",
                        faker.name().firstName(),
                        faker.name().lastName(),
                        2,faker.name().username(),
                        faker.internet().emailAddress())
                .enterCV("valid_cv.pdf")
                .enterPassword("Passwo124")// many digit and 9 letter
                .clickButton()
                .AssertFormSubmitSuccess();
        Driver.closeDriver();
    }


    @Test
    public void test010() {
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        RegistrationPage registrationPage = new RegistrationPage();
        Faker faker = new Faker();
        registrationPage
                .UserRegisteation("123-43-5678",
                        faker.name().firstName(),
                        faker.name().lastName(),
                        2,faker.name().username(),
                        faker.internet().emailAddress())
                .enterCV("valid_cv.pdf")
                .enterPassword("Pass  wo12")// space
                .clickButton()
                .AssertFormSubmitSuccess();
        Driver.closeDriver();
    }

    @Test
    public void test011() {
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        RegistrationPage registrationPage = new RegistrationPage();
        Faker faker = new Faker();
        registrationPage
                .UserRegisteation("123-43-5678",
                        faker.name().firstName(),
                        faker.name().lastName(),
                        2,faker.name().username(),
                        faker.internet().emailAddress())
                .enterCV("valid_cv.pdf")
                .enterPassword("Passwo1@")// special character
                .clickButton()
                .AssertFormSubmitSuccess();
        Driver.closeDriver();
    }

    @Test
    public void test012() {
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        RegistrationPage registrationPage = new RegistrationPage();
        Faker faker = new Faker();
        registrationPage
                .UserRegisteation("123-43-5678",
                        faker.name().firstName(),
                        faker.name().lastName(),
                        2,faker.name().username(),
                        faker.internet().emailAddress())
                .enterCV("valid_cv.pdf")
                .enterPassword("Passwo12Passwo12")// long password
                .clickButton()
                .AssertFormSubmitSuccess();
        Driver.closeDriver();
    }





}