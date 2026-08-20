package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class BrandPage {

    WebDriver driver;
    WebDriverWait wait;

    public BrandPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // locate elements using PageFactory

    @FindBy(xpath = "//h2[contains(text(),'Browse Bikes By')]")
    WebElement browseSection;

    @FindBy(xpath = "//li[contains(text(),'Brand')]")
    WebElement brandTab;

    @FindBy(xpath = "//div[normalize-space()='BMW']")
    WebElement bmw;

    @FindBy(xpath = "//h1[contains(text(),'BMW Bikes')]")
    WebElement bmwTitle;

    @FindBy(xpath = "//a[contains(text(),'Cruiser Bikes')]")
    WebElement cruiser;

    // scroll to section
    public void scrollToBrowseSection() {

        wait.until(ExpectedConditions.visibilityOf(browseSection));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", browseSection);
    }

    // click brand tab
    public void clickBrandTab() throws InterruptedException {

        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//li[contains(text(),'Brand')]")));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // scroll to element
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", brandTab);

        Thread.sleep(500);

        // click using javascript
        js.executeScript("arguments[0].click();", brandTab);
    }

    public void selectBMW() {

        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//div[normalize-space()='BMW']")));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // scroll to element
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", bmw);

        try { Thread.sleep(500); } catch (Exception e) {}

        // click using javascript
        js.executeScript("arguments[0].click();", bmw);
    }

    public void clickCruiserBikes() {

        // wait for page load
        wait.until(ExpectedConditions.visibilityOf(bmwTitle));

        // wait for cruiser clickable
        wait.until(ExpectedConditions.elementToBeClickable(cruiser));

        // scroll to element
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", cruiser);

        // click using javascript
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", cruiser);
    }
}
