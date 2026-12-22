
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    By homeLogo = By.xpath("//a[contains(.,'Home')]");
    By signupLoginButton = By.xpath("//a[contains(.,'Signup / Login')]");
    By testcaseButton = By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[5]/a");
    By testCaseTest = By.xpath("//*[@id=\"form\"]/div/div[1]/div/h2/b");
    By productsButton = By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[2]/a");

    By subscraptionTitle = By.xpath("//*[@id=\"footer\"]/div[1]/div/div/div[2]/div/h2");
    By subsEmail = By.id("susbscribe_email");
    By subsButton = By.id("subscribe");
    By subscriptionSuccess = By.id("success-subscribe");
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isHomePageVisible() {

        return driver.getTitle().equals("Automation Exercise");
    }

    public void clickSignupLogin() {

        driver.findElement(signupLoginButton).click();
    }

    public void clickTestCase() {
        driver.findElement(testcaseButton).click();
    }

    public boolean testcasesucess() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(testCaseTest)).isDisplayed();
    }

    public void clickproducts() {
        driver.findElement(productsButton).click();
    }


    // Scroll down to Subscription section
    public void scrollToSubscription() {

        WebElement subscription =
                wait.until(ExpectedConditions.visibilityOfElementLocated(subscraptionTitle));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);", subscription
        );
    }

    public boolean isSubscriptionVisible() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(subscraptionTitle)
        ).isDisplayed();
    }

    public void subscribe(String email) {
        driver.findElement(subsEmail).sendKeys(email);
        driver.findElement(subsButton).click();
    }

    public boolean isSubscriptionSuccessVisible() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(subscriptionSuccess)).isDisplayed();
    }

}
