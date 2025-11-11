package pages;

import dev.failsafe.internal.util.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.InventoryPage;

import java.util.List;

public class LoginPage {
private WebDriver driver;

private By username= By.id("user-name");

private By password= By.id("password");

private By submit= By.id("login-button");

public LoginPage(WebDriver driver) {
    this.driver = driver;
}
    public LoginPage enterUsername(String name) {

        driver.findElement(username).sendKeys(name);
        return this;
    }

    public LoginPage enterPassword(String password) {
        driver.findElement(this.password).sendKeys(password);
        return this;
    }

    public InventoryPage clickSubmit() {
        driver.findElement(submit).click();
        return new InventoryPage(driver);
    }

    public InventoryPage login(String username , String password) {

        driver.findElement(this.username).sendKeys(username);
        driver.findElement(this.password).sendKeys(password);
        driver.findElement(submit).click();

        return new InventoryPage(driver);
    }
     String msg;

    public String printErrormessage() {
        List<WebElement> errors = driver.findElements(By.cssSelector("h3[data-test='error']"));
        if (!errors.isEmpty()) {
            String msg = errors.get(0).getText();
            if (msg.contains("required")) {
                return "Password is required";
            } else {
                return "Username and password don't match";
            }
        }

    return "";


}}