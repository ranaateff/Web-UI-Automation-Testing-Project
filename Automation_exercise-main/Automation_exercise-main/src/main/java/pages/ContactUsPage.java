package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.Alert;

import java.time.Duration;

public class ContactUsPage {
    WebDriver driver;
    WebDriverWait wait;

    By contactButton = By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[8]/a");
    By getinTouch = By.xpath("//*[@id=\"contact-page\"]/div[2]/div[1]/div/h2");
    By Sucess=By.xpath("//*[@id=\"contact-page\"]/div[2]/div[1]/div/div[2]");
    By Name= By.name("name");
    By Email=By.name("email");
    By Subject=By.name("subject");
    By Message=By.id("message");
    By homebutton=By.xpath("//*[@id=\"form-section\"]/a");
By SubmitButton=By.name("submit");
    public ContactUsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickContactUs() {
        driver.findElement(contactButton).click();
    }

    public boolean isGetinTouchVisible() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(getinTouch)
        ).isDisplayed();
    }
    public void enterData(String name,String email,String subject,String message){
        driver.findElement(Name).sendKeys(name);
        driver.findElement(Email).sendKeys(email);
        driver.findElement(Subject).sendKeys(subject);
        driver.findElement(Message).sendKeys(message);
        driver.findElement(SubmitButton).click();

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();

    }
    public boolean SucessVisible() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(Sucess)
        ).isDisplayed();
    }

    public void returnHome(){
driver.findElement(homebutton).click();
    }
}
