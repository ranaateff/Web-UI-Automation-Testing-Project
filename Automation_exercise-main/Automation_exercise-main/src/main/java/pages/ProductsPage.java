
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductsPage {

    WebDriver driver;
    WebDriverWait wait;

    By allProductsTitle = By.xpath("//h2[text()='All Products']");
    By productsList = By.cssSelector(".features_items .product-image-wrapper");
    By firstViewProduct = By.xpath("(//a[contains(@href,'/product_details/')])[1]");

    By productName = By.xpath("/html/body/section/div/div/div[2]/div[2]/div[2]/div/h2");
    By category = By.xpath("/html/body/section/div/div/div[2]/div[2]/div[2]/div/p[1]");
    By price = By.xpath("/html/body/section/div/div/div[2]/div[2]/div[2]/div/span/span");
    By availability = By.xpath("/html/body/section/div/div/div[2]/div[2]/div[2]/div/p[2]/b");
    By condition = By.xpath("/html/body/section/div/div/div[2]/div[2]/div[2]/div/p[3]");
    By brand = By.xpath("//div[@class='product-information']/p[contains(.,'Brand:')]");

    By searchName=By.id("search_product");
    By searchButton=By.id("submit_search");
    By searchProducts=By.xpath("/html/body/section[2]/div/div/div[2]/div/h2");
    By allSearchProducts=By.xpath("/html/body/section[2]/div/div/div[2]/div");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean AllProductsVisible() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(allProductsTitle)
        ).isDisplayed();
    }

    public boolean isProductsListVisible() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(productsList)
        ).isDisplayed();
    }

    public void clickFirstViewProduct() {
        wait.until(
                ExpectedConditions.elementToBeClickable(firstViewProduct)
        ).click();
    }
    public boolean isProductDetailsVisible() {

        return wait.until(ExpectedConditions.visibilityOfElementLocated(productName)).isDisplayed();
    }

    public boolean areAllProductDetailsVisible() {

        return wait.until(ExpectedConditions.visibilityOfElementLocated(productName)).isDisplayed()
                && driver.findElement(category).isDisplayed()
                && driver.findElement(price).isDisplayed()
                && driver.findElement(availability).isDisplayed()
                && driver.findElement(condition).isDisplayed()
                && driver.findElement(brand).isDisplayed();
    }

    public void searchProduct(String name){
        driver.findElement(searchName).sendKeys(name);
        driver.findElement(searchButton).click();
    }

    public boolean isSearchProductsVisible() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchProducts)
        ).isDisplayed();
    }

    public boolean areSearchResultsVisible() {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(allSearchProducts)
        );

        return driver.findElements(allSearchProducts).stream()
                .allMatch(product -> product.isDisplayed());
    }
}

