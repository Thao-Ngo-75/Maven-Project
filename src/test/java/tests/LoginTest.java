package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void testLoginSuccess() {
        LoginPage loginPage = new LoginPage(driver);

        // Step action
        loginPage.login("standard_user", "secret_sauce");

        // Verify URL chuyển đúng sau khi login
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("inventory.html"), "ERROR: Login failed - URL is incorrect!");

        // Verify tiêu đề Products xuất hiện
        String pageTitle = driver.findElement(org.openqa.selenium.By.className("title")).getText();
        Assert.assertEquals(pageTitle, "Products", "ERROR: Page title is incorrect!");
    }
}
