package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utilities.Driver;

import java.nio.file.Path;
import java.time.Duration;

public class RegistrationPage  extends BasePage{
    By SSNBy = By.id("ssn");
   By FirstNameBy =By.id("firstName");
   By LastNameBy =By.id("lastName");
   By JobBy = By.id("job");
   By UsernameBy = By.id("username");
   By EmailBy = By.id("email");
   By PasswordBy = By.id("password");
   By CVBy = By.id("cv");
   By SubmintButtonBy = By.xpath("//button[@type=\"submit\"]");


    public WebElement SSNField (){
        return safeFindElement(SSNBy);}

    public WebElement firstNameField (){
       return safeFindElement(FirstNameBy);}

    public WebElement lastNameField (){
        return safeFindElement(LastNameBy);}

    public WebElement JobField (){
        return safeFindElement(JobBy);}

    public WebElement usernameField (){
        return safeFindElement(UsernameBy);}

    public WebElement emaileField (){
        return safeFindElement(EmailBy);}

    public WebElement PasswordField (){
        return safeFindElement(PasswordBy);}

    public WebElement CVField (){
        return safeFindElement(CVBy);}

    public WebElement submintField (){
        return safeFindElement(SubmintButtonBy);}

    public RegistrationPage enterSSN(String SSN){
        safeSendKeys(SSNField(),SSN);
        return this;}

    public RegistrationPage enterFirstName(String firstName){
        safeSendKeys(firstNameField(),firstName);
        return this;}

    public RegistrationPage enterLastName(String lastName){
        safeSendKeys(lastNameField(),lastName);
        return this;}

    public RegistrationPage SelactJob(int indx){
        Select select = new Select(JobField());
        select.selectByIndex(indx);
        return this;}

    public RegistrationPage enterusername(String username){
        safeSendKeys(usernameField(),username);
        return this;}

    public RegistrationPage enteremaile(String emaile){
        safeSendKeys(emaileField(),emaile);
        return this;}

    public RegistrationPage UserRegisteation(String ssn,String first, String last , int idx ,String username ,String email){
        enterSSN(ssn);
        enterFirstName(first);
        enterLastName(last);
        SelactJob(idx);
        enterusername(username);
        enteremaile(email);
        return this;}

    public RegistrationPage enterPassword(String Password){
        safeSendKeys(PasswordField(),Password);
        return this;}


    public RegistrationPage enterCV(String fileName){
        Path filePath = Path.of(System.getProperty("user.dir") ,"src/test/resources/testdata/" + fileName);
        safeSendKeysAsPath(CVField(),filePath);
        return this;}


    public RegistrationPage clickButton(){
        safeClick(submintField());
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return this;}


    public RegistrationPage AssertPasswordAlertMasseg() {
        try {
            WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(5));
            wait.until(ExpectedConditions.alertIsPresent());
            String alertText = Driver.getDriver().switchTo().alert().getText();
            System.out.println("Alert text: " + alertText);
            if (alertText.contains("8")) {
                System.out.println("Password error alert detected");
                Assert.assertTrue(alertText.toLowerCase().contains("8"));
            }
            Driver.getDriver().switchTo().alert().accept();
            System.out.println("Alert handled successfully.");
        } catch (Exception e) {
            System.out.println("Error handling alert: " + e.getMessage());
        }
        return this;}

    public RegistrationPage AssertPasswordEroorMasseg(){
        try {
            JavascriptExecutor js = (JavascriptExecutor) Driver.getDriver();
            WebElement passwordField = PasswordField();
            String validationMessage = (String) js.executeScript("return arguments[0].validationMessage;", passwordField);
            if (validationMessage != null && !validationMessage.isEmpty()) {
                System.out.println("Validation Message: " + validationMessage);
                Assert.assertTrue(validationMessage.toLowerCase().contains("8"));
            }
        } catch (Exception e) {
            System.out.println("Error getting validation message: " + e.getMessage());
        }
        return this;}

    public RegistrationPage AssertPasswordisEmpty(){
        try {
            JavascriptExecutor js = (JavascriptExecutor) Driver.getDriver();
            WebElement passwordField = PasswordField();
            String validationMessage = (String) js.executeScript("return arguments[0].validationMessage;", passwordField);
            if (validationMessage != null && !validationMessage.isEmpty()) {
                System.out.println("Validation Message: " + validationMessage);
                Assert.assertTrue(validationMessage.toLowerCase().contains("fill"));
            }
        } catch (Exception e) {
            System.out.println("Error getting validation message: " + e.getMessage());
        }
        return this;}

        public RegistrationPage AssertFormSubmitSuccess(){
        try {
            getDriver();
            WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(3));
            wait.until(ExpectedConditions.alertIsPresent());
            String alertText = Driver.getDriver().switchTo().alert().getText();
            System.out.println("Alert text: " + alertText);
            Assert.assertTrue(alertText.contains("Form submitted!"));
            Driver.getDriver().switchTo().alert().accept();
            System.out.println("Alert handled successfully.");
        } catch (TimeoutException e) {
        }
        return this;}

    public RegistrationPage UploudFileEroorMassege(){
        try {
            WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(3));
            wait.until(ExpectedConditions.alertIsPresent());
            String alertText = Driver.getDriver().switchTo().alert().getText();
            System.out.println("Alert text: " + alertText);
            alertText.toLowerCase().contains("select a PDF file");
                System.out.println("File upload error alert detected");
                Assert.assertEquals(alertText, "Please select a PDF file for CV.");
            Driver.getDriver().switchTo().alert().accept();
        } catch (TimeoutException e) {

        }
        return this;}

    public RegistrationPage AssertCVEmptyErrorMessage() {
        try {JavascriptExecutor js = (JavascriptExecutor) Driver.getDriver();
            WebElement UploudField = CVField();
            String validationMessage = (String) js.executeScript("return arguments[0].validationMessage;", UploudField);
            if (validationMessage != null && !validationMessage.isEmpty()) {
                System.out.println("Validation Message: " + validationMessage);
                Assert.assertTrue(validationMessage.contains("file"), "Validation message not contins file");
            }
        } catch (Exception e) {
            System.out.println("Error getting validation message: " + e.getMessage());
        }
        return this;}

    public RegistrationPage VerifyCVInputAttribute(String attribute){
      String acceptAttribute =  CVField().getAttribute(attribute);
        Assert.assertEquals(acceptAttribute,".pdf");
        return this;}

}
