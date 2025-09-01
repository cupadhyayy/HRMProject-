package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class AdminPage {
    WebDriver driver;
    WebDriverWait wait;

    public AdminPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//span[normalize-space()='Admin']")
    WebElement adminMenu;

    @FindBy(xpath = "//ul[@class='oxd-main-menu']//li//span")
    List<WebElement> sideMenuOptions;

    @FindBy(xpath = "//label[text()='Username']/following::input[1]")
    WebElement usernameField;

    @FindBy(xpath = "//label[text()='User Role']/following::div[contains(@class,'oxd-select-text')][1]")
    WebElement userRoleDropdown;

    @FindBy(xpath = "//label[text()='Status']/following::div[contains(@class,'oxd-select-text')][1]")
    WebElement statusDropdown;

    @FindBy(xpath = "//button[normalize-space()='Search']")
    WebElement searchButton;

    @FindBy(xpath = "//button[normalize-space()='Reset']")
    WebElement resetButton;

    @FindBy(xpath = "//div[@role='table']//div[@role='row' and position()>1]")
    List<WebElement> resultRows;

    public void clickAdminMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(adminMenu)).click();
        // Ensure Admin page loaded
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h5[normalize-space()='System Users']")));
    }

    public int getSideMenuCount() {
        wait.until(ExpectedConditions.visibilityOfAllElements(sideMenuOptions));
        return sideMenuOptions.size();
    }

    public void searchByUsername(String username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h5[normalize-space()='System Users']")));

        wait.until(ExpectedConditions.visibilityOf(usernameField)).clear();
        usernameField.sendKeys(username);

        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();

        // Wait for results table to load
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                By.xpath("//div[@role='table']//div[@role='row']"), 1));
    }

    public void searchByUserRole(String role) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h5[normalize-space()='System Users']")));

        wait.until(ExpectedConditions.elementToBeClickable(userRoleDropdown)).click();

        // Wait until options are visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@role='option']/span[normalize-space()='" + role + "']")))
                .click();

        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();

        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                By.xpath("//div[@role='table']//div[@role='row']"), 1));
    }

    public void searchByStatus(String status) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h5[normalize-space()='System Users']")));

        wait.until(ExpectedConditions.elementToBeClickable(statusDropdown)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@role='option']/span[normalize-space()='" + status + "']")))
                .click();

        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();

        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                By.xpath("//div[@role='table']//div[@role='row']"), 1));
    }

    public int getResultCount() {
        wait.until(ExpectedConditions.visibilityOfAllElements(resultRows));
        return resultRows.size();
    }

    public void resetSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(resetButton)).click();
        wait.until(ExpectedConditions.visibilityOf(usernameField)); // Ensure reset is complete
    }
}
