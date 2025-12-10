package exercicio04.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SignupLoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public SignupLoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Campos iniciais de signup/login
    private By nameInput = By.name("name");
    private By emailInput = By.xpath("//input[@data-qa='signup-email']");
    private By signupButton = By.xpath("//button[@data-qa='signup-button']");
    private By loginEmail = By.xpath("//input[@data-qa='login-email']");
    private By loginPassword = By.xpath("//input[@data-qa='login-password']");
    private By loginButton = By.xpath("//button[@data-qa='login-button']");
    private By loginError = By.xpath("//p[text()='Your email or password is incorrect!']");

    // Campos do formulário "Enter Account Information"
    private By genderMr = By.xpath("//input[@name='title' and @value='Mr']");
    private By genderMrs = By.xpath("//input[@name='title' and @value='Mrs']");
    private By passwordInput = By.xpath("//input[@data-qa='password']");
    private By daysDropdown = By.xpath("//select[@data-qa='days']");
    private By monthsDropdown = By.xpath("//select[@data-qa='months']");
    private By yearsDropdown = By.xpath("//select[@data-qa='years']");
    private By firstNameInput = By.xpath("//input[@data-qa='first_name']");
    private By lastNameInput = By.xpath("//input[@data-qa='last_name']");
    private By address1Input = By.xpath("//input[@data-qa='address']");
    private By address2Input = By.xpath("//input[@data-qa='address2']");
    private By countryDropdown = By.xpath("//select[@data-qa='country']");
    private By stateInput = By.xpath("//input[@data-qa='state']");
    private By cityInput = By.xpath("//input[@data-qa='city']");
    private By zipcodeInput = By.xpath("//input[@data-qa='zipcode']");
    private By mobileNumberInput = By.xpath("//input[@data-qa='mobile_number']");
    private By createAccountButton = By.xpath("//button[@data-qa='create-account']");
    private By continueButton = By.xpath("//a[text()='Continue']");

    // Métodos iniciais de signup/login
    public void enterSignupDetails(String name, String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput)).sendKeys(name);
        driver.findElement(emailInput).sendKeys(email);
    }

    public void clickSignup() {
        driver.findElement(signupButton).click();
    }

    // Preenche formulário completo de cadastro
    public void fillAccountInformation(String gender, String password, String day, String month, String year,
                                       boolean newsletter, boolean optin,
                                       String firstName, String lastName,
                                       String address1, String address2,
                                       String country, String state, String city,
                                       String zipcode, String mobileNumber) {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Gender
        if (gender.equalsIgnoreCase("Mr"))
            wait.until(ExpectedConditions.elementToBeClickable(genderMr)).click();
        else
            wait.until(ExpectedConditions.elementToBeClickable(genderMrs)).click();

        driver.findElement(passwordInput).sendKeys(password);

        // Date of birth
        new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(daysDropdown))).selectByValue(day);
        new Select(driver.findElement(monthsDropdown)).selectByValue(month);
        new Select(driver.findElement(yearsDropdown)).selectByValue(year);

        // Newsletter / Optin clicando via JavaScript
        if (newsletter)
            js.executeScript("arguments[0].click();", driver.findElement(By.id("newsletter")));
        if (optin)
            js.executeScript("arguments[0].click();", driver.findElement(By.id("optin")));

        // Address info
        driver.findElement(firstNameInput).sendKeys(firstName);
        driver.findElement(lastNameInput).sendKeys(lastName);
        driver.findElement(address1Input).sendKeys(address1);
        driver.findElement(address2Input).sendKeys(address2);
        new Select(driver.findElement(countryDropdown)).selectByVisibleText(country);
        driver.findElement(stateInput).sendKeys(state);
        driver.findElement(cityInput).sendKeys(city);
        driver.findElement(zipcodeInput).sendKeys(zipcode);
        driver.findElement(mobileNumberInput).sendKeys(mobileNumber);

        // Submit
        driver.findElement(createAccountButton).click();
    }

    // Login
    public void login(String email, String password) {
        driver.findElement(loginEmail).sendKeys(email);
        driver.findElement(loginPassword).sendKeys(password);
        driver.findElement(loginButton).click();
    }

    public boolean isLoginErrorDisplayed() {
        return driver.findElement(loginError).isDisplayed();
    }

    public void clickContinueAfterSignup() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }
}

