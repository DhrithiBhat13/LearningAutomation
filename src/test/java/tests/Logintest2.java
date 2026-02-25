package tests;

import Base.BaseTest;
import Pages.HomePage;
import Pages.LoginPage;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import org.testng.SkipException;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Logintest2 extends BaseTest {
    @Test
    public void logintest1() {
        LoginPage loginPage=new LoginPage(page);
        HomePage homePage=new HomePage(page);
        test.info("Navigating to login page");
        page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        waitforPageLoad(3000);

        test.info("Adding username");
        loginPage.addUsername("Admin");

        test.info("Adding password");
        loginPage.addPassword("admin123");

        test.info("Clicking login button");
        loginPage.clickLoginButton();

        test.info("Verifying home page");
        homePage.clickTimeLink();

        test.info("All the tests are completed");

    }

    @Test
    public void logintest2() {
        test.skip("Skipping this test case");
        throw new SkipException("Skipping this test case");
    }

    private void waitforPageLoad(int timeoutMillis) {
        try {
            Thread.sleep(timeoutMillis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
    }


}
