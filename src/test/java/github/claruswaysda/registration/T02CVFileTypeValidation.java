package github.claruswaysda.registration;

import com.github.javafaker.Faker;
import org.testng.annotations.Test;
import pages.RegistrationPage;
import utilities.ConfigReader;
import utilities.Driver;

public class T02CVFileTypeValidation {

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
                .enterPassword("Passwo12")//correct password
                .enterCV("valid_cv.pdf")//Required extension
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
                .enterPassword("Passwo12")
                .enterCV("invalid_cv.docx")
                .clickButton()
                .UploudFileEroorMassege();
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
                .enterPassword("Passwo12")
                .enterCV("invalid_cv.doc")
                .clickButton()
                .UploudFileEroorMassege();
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
                .enterPassword("Passwo12")
                .enterCV("invalid_cv.txt")
                .clickButton()
                .UploudFileEroorMassege();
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
                .enterPassword("Passwo12")
                .enterCV("invalid_cv.jpg")
                .clickButton()
                .UploudFileEroorMassege();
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
                .enterPassword("Passwo12")
                .enterCV("invalid_cv.png")
                .clickButton()
                .UploudFileEroorMassege();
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
                .enterPassword("Passwo12")
                .enterCV("invalid_cv.exe")
                .clickButton()
                .UploudFileEroorMassege();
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
                .enterPassword("Passwo12")
                .clickButton()//without upload file
                .AssertCVEmptyErrorMessage();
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
                .enterPassword("Passwo12")
                .enterCV("invalid_cv.doc.txt")//Extension spoofing
                .clickButton()
                .UploudFileEroorMassege();
        Driver.closeDriver();
    }

     @Test
    public void test10() {//Browser Level Behavior
        Driver.getDriver().get(ConfigReader.getProperty("url"));
        RegistrationPage registrationPage = new RegistrationPage();
        registrationPage.VerifyCVInputAttribute("accept");
        Driver.closeDriver();
    }


}
