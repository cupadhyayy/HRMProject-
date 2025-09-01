package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.BaseTest;
import utils.ExcelUtils;
import java.io.IOException;

public class LoginTests extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] loginDataProvider() throws IOException {
        return ExcelUtils.getTableArray("loginData.xlsx", "LoginData");
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password, String expected) {
        test = extent.createTest("Login Test with Username: " + username);
        LoginPage loginPage = new LoginPage(driver);
        boolean loginSuccessful = loginPage.loginAndVerify(username, password);
        takeScreenshot(username);
        if (expected.equalsIgnoreCase("PASS")) {
            Assert.assertTrue(loginSuccessful, "Login should succeed for valid credentials.");
            loginPage.logout();
        } else {
            Assert.assertFalse(loginSuccessful, "Login should fail for invalid credentials.");
        }
    }
}
