package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AdminPage;
import pages.LoginPage;
import utils.BaseTest;

public class AdminTests extends BaseTest {

    @Test(priority = 1)
    public void testMenuOptionCount() {
        test = extent.createTest("Verify Side Menu Count");
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.loginAndVerify("Admin", "admin123"), "Login failed!");
        AdminPage adminPage = new AdminPage(driver);
        adminPage.clickAdminMenu();
        int count = adminPage.getSideMenuCount();
        System.out.println("Side Menu Count: " + count);
        Assert.assertEquals(count, 12);
        takeScreenshot("SideMenuCount");
    }

    @Test(priority = 2)
    public void searchByUsername() {
        test = extent.createTest("Search by Username");
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.loginAndVerify("Admin", "admin123"), "Login failed!");
        AdminPage adminPage = new AdminPage(driver);
        adminPage.clickAdminMenu();
        adminPage.searchByUsername("Admin");
        System.out.println("Result Count: " + adminPage.getResultCount());
        takeScreenshot("SearchByUsername");
        adminPage.resetSearch();
    }

    @Test(priority = 3)
    public void searchByUserRole() {
        test = extent.createTest("Search by User Role");
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.loginAndVerify("Admin", "admin123"), "Login failed!");
        AdminPage adminPage = new AdminPage(driver);
        adminPage.clickAdminMenu();
        adminPage.searchByUserRole("Admin");
        System.out.println("Result Count: " + adminPage.getResultCount());
        takeScreenshot("SearchByUserRole");
        adminPage.resetSearch();
    }

    @Test(priority = 4)
    public void searchByStatus() {
        test = extent.createTest("Search by Status");
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.loginAndVerify("Admin", "admin123"), "Login failed!");
        AdminPage adminPage = new AdminPage(driver);
        adminPage.clickAdminMenu();
        adminPage.searchByStatus("Enabled");
        System.out.println("Result Count: " + adminPage.getResultCount());
        takeScreenshot("SearchByStatus");
    }
}
