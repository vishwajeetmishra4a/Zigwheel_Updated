package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // locate elements using PageFactory

    @FindBy(id = "des_lIcon")
    WebElement loginIcon;

    @FindBy(xpath = "//div[contains(@class,'googleSignIn')]")
    WebElement googleBtn;

    public void googleLoginValidation() {

        String parent = driver.getWindowHandle();

        try {
            // click login icon
            wait.until(ExpectedConditions.elementToBeClickable(loginIcon));
            loginIcon.click();

            // wait for google button
            wait.until(ExpectedConditions.visibilityOf(googleBtn));

            // check visibility
            if (googleBtn.isDisplayed()) {
                System.out.println("\nINFO: Google Login option is available.");
                System.out.println("INFO: Skipping login due to OAuth restriction\n");
            }

        } catch (TimeoutException e) {
            System.out.println("\nWARNING: Login or Google button not found.\n");

        } catch (Exception e) {
            System.out.println("\nERROR: Unexpected issue.");
            System.out.println("Details: " + e.getMessage() + "\n");

        } finally {
            // switch back to parent window
            driver.switchTo().window(parent);
        }
    }
}
