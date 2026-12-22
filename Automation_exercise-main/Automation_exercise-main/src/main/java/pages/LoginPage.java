
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "//h2[text()='Login to your account']")
    public WebElement loginHeading;



    By signupHeading =
            By.xpath("//h2[text()='New User Signup!']");

    By loginEmail =
            By.cssSelector("[data-qa='login-email']");

    By loginPassword =
            By.cssSelector("[data-qa='login-password']");

    By loginButton =
            By.cssSelector("[data-qa='login-button']");

    By signupName =
            By.cssSelector("[data-qa='signup-name']");

    By signupEmail =
            By.cssSelector("[data-qa='signup-email']");

    By signupButton =
            By.cssSelector("[data-qa='signup-button']");

    By errorMessage =
            By.xpath("//*[contains(text(),'Your email or password is incorrect!')]");

    By existingEmailError =
            By.xpath("//*[contains(text(),'Email Address already exist!')]");

    public LoginPage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);


        wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));
    }

    public boolean isLoginHeadingVisible() {


        return wait.until(
                ExpectedConditions.visibilityOfElementLocated((By) loginHeading)
        ).isDisplayed();
    }

    public boolean isSignupHeadingVisible() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(signupHeading)
        ).isDisplayed();
    }

    public void login(String email, String password) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(loginEmail))
                .sendKeys(email);

        driver.findElement(loginPassword).sendKeys(password);

        driver.findElement(loginButton).click();
    }

    public void signup(String name, String email) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(signupName))
                .sendKeys(name);

        driver.findElement(signupEmail).sendKeys(email);

        driver.findElement(signupButton).click();
    }

    public boolean isInvalidLoginMessageVisible() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(errorMessage)
        ).isDisplayed();
    }

    public boolean isExistingEmailMessageVisible() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(existingEmailError)
        ).isDisplayed();
    }
}
