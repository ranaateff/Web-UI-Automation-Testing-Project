

package tests;

import base.BaseTest;
import org.testng.annotations.DataProvider;
import pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegisterLoginTest extends BaseTest {

    String name = "rana";
    String password = "rana@123";

    String email;


    public String registerNewUser(String name, String password) {

        String uniqueEmail =
                name + System.currentTimeMillis() + "@gmail.com";

        HomePage home = new HomePage(driver);

        LoginPage login = new LoginPage(driver);

        SignupPage signup = new SignupPage(driver);

        AccountPage account = new AccountPage(driver);

        home.clickSignupLogin();

        Assert.assertTrue(login.isSignupHeadingVisible());

        login.signup(name, uniqueEmail);

        signup.createAccount(
                password,
                name,
                "ahmed",
                "Cairo"
        );

        Assert.assertTrue(signup.isAccountCreated());

        account.clickContinue();

        Assert.assertTrue(account.isLoggedIn());

        return uniqueEmail;
    }


    // TC01: Register User

    @Test
    public void testRegisterUser() {

        HomePage home = new HomePage(driver);

        LoginPage login = new LoginPage(driver);

        AccountPage account = new AccountPage(driver);


        home.clickSignupLogin();

        Assert.assertTrue(login.isSignupHeadingVisible());

        email = "rana" + System.currentTimeMillis() + "@gmail.com";

        login.signup(name, email);

        sleep(2);

        SignupPage signup = new SignupPage(driver);

        signup.createAccount(
                password,
                "rana",
                "ahmed",
                "Cairo"
        );


        Assert.assertTrue(signup.isAccountCreated());

        account.clickContinue();

        Assert.assertTrue(account.isLoggedIn());

        account.deleteAccount();

        sleep(2);

        Assert.assertTrue(account.isAccountDeleted());
    }

    // TC02: Login with correct email and password


    @DataProvider(name = "users")
    public Object[][] getUsers() {
        return new Object[][]{
                {"rana", "rana@123"},
                {"ahmed", "ahmed@123"},
                {"mona", "mona@123"}
        };
    }

    @Test(dataProvider = "users")
    public void testLoginWithCorrectCredentials(String name, String password) {

        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);
        AccountPage account = new AccountPage(driver);

        sleep(2);

        Assert.assertTrue(home.isHomePageVisible());

        // Create an existing user first
        String email = registerNewUser(name, password);

        sleep(2);

        // Logout
        account.logout();

        sleep(2);

        // Login again
        Assert.assertTrue(login.isLoginHeadingVisible());

        login.login(email, password);

        sleep(3);

        Assert.assertTrue(account.isLoggedIn());

        sleep(2);

        account.deleteAccount();

        sleep(2);

        Assert.assertTrue(account.isAccountDeleted());
    }


    // TC03: Login with incorrect email and password
    @DataProvider(name = "invalidUsers")
    public Object[][] getInvalidUsers() {
        return new Object[][]{
                {"wrongemail@gmail.com", "WrongPassword123"},
                {"rana@gmail.com", "wrongpassword"}
        };
    }

    @Test(dataProvider = "invalidUsers")
    public void testLoginWithIncorrectCredentials(String email, String password) {

        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);

        sleep(2);

        Assert.assertTrue(home.isHomePageVisible());

        home.clickSignupLogin();

        sleep(2);

        Assert.assertTrue(login.isLoginHeadingVisible());

        login.login(email, password);

        sleep(3);

        Assert.assertTrue(login.isInvalidLoginMessageVisible());
    }

    // TC04: Logout User

    @Test
    public void testLogoutUser() {

        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);
        AccountPage account = new AccountPage(driver);

        sleep(2);

        Assert.assertTrue(home.isHomePageVisible());

        // Register and login
        email = registerNewUser(name, password);

        sleep(2);

        // Logout
        account.logout();

        sleep(2);

        Assert.assertTrue(
                login.isLoginHeadingVisible()
        );
    }

    @Test
    public void testRegisterWithExistingEmail() {

        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);
        AccountPage account = new AccountPage(driver);

        sleep(2);

        Assert.assertTrue(home.isHomePageVisible());

        // Create an account first
        email = registerNewUser(name, password);

        sleep(2);

        // Logout from existing account
        account.logout();

        sleep(2);

        // Try registering with the same email
        home.clickSignupLogin();

        sleep(2);

        Assert.assertTrue(login.isSignupHeadingVisible());

        login.signup(name, email);

        sleep(3);

        // Verify error message
        Assert.assertTrue(
                login.isExistingEmailMessageVisible()
        );
    }

    //TC06
    @Test
    public void ContactUs() {
        HomePage home = new HomePage(driver);
        ContactUsPage contact = new ContactUsPage(driver);

        sleep(2);

        Assert.assertTrue(home.isHomePageVisible());
        sleep(2);
        contact.clickContactUs();
        sleep(2);
        Assert.assertTrue(contact.isGetinTouchVisible());
        sleep(2);
        contact.enterData("rana", "rana@gmail.com", "hiii", "testtt");
        sleep(2);
        Assert.assertTrue(contact.SucessVisible());
        sleep(2);
        contact.returnHome();
        sleep(2);
        Assert.assertTrue(home.isHomePageVisible());
    }

    //TC07
    @Test
    public void testCase() {
        HomePage home = new HomePage(driver);
        sleep(2);

        Assert.assertTrue(home.isHomePageVisible());
        sleep(2);
        home.clickTestCase();
        sleep(2);
        home.testcasesucess();
        sleep(2);
    }
//TC08
    @Test
    public void allProducts() {
        HomePage home = new HomePage(driver);
        ProductsPage product = new ProductsPage(driver);
        sleep(2);

        Assert.assertTrue(home.isHomePageVisible());
        sleep(2);
        home.clickproducts();
        sleep(2);
        Assert.assertTrue( product.AllProductsVisible());
        sleep(2);
        Assert.assertTrue(product.isProductsListVisible());
        sleep(2);
        product.clickFirstViewProduct();
        sleep(2);
        Assert.assertTrue(product.isProductDetailsVisible());
        sleep(2);
        Assert.assertTrue(product.areAllProductDetailsVisible());

    }

    //TC09
    @Test
    public void search(){
        HomePage home = new HomePage(driver);
        ProductsPage product = new ProductsPage(driver);
        sleep(2);
        Assert.assertTrue(home.isHomePageVisible());
        sleep(2);
        home.clickproducts();
        sleep(2);
        Assert.assertTrue( product.AllProductsVisible());
        product.searchProduct("top");
        Assert.assertTrue(product.isSearchProductsVisible());
        Assert.assertTrue(product.areSearchResultsVisible());
    }
//TC10
    @Test
    public void verifySubscription() {

        HomePage homePage = new HomePage(driver);

        Assert.assertTrue(
                homePage.isHomePageVisible());

        homePage.scrollToSubscription();

        Assert.assertTrue(homePage.isSubscriptionVisible());

        homePage.subscribe("rana123@gmail.com");

        Assert.assertTrue(homePage.isSubscriptionSuccessVisible());
    }

}
