package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class ElectricCarsPage {

    WebDriver driver;
    WebDriverWait wait;

    public ElectricCarsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // locate elements using PageFactory

    @FindBy(xpath = "//span[contains(text(),'NEW CARS')]")
    WebElement newCars;

    @FindBy(xpath = "//a[@data-track-label='nav-ev-cars']")
    WebElement electricCars;

    @FindBy(xpath = "//h1[contains(text(),'Electric Cars')]")
    WebElement pageTitle;

    @FindBy(xpath = "(//li[contains(@class,'modelItem')]//img)[1]")
    WebElement firstCar;

    @FindBy(xpath = "//h1")
    WebElement carName;

    @FindBy(xpath = "//span[contains(text(),'Rs')]")
    WebElement carPrice;  

    // navigate to electric cars page
    public void goToElectricCars() {

        // wait and hover new cars menu
        wait.until(ExpectedConditions.visibilityOf(newCars));
        new Actions(driver).moveToElement(newCars).perform();

        // click electric cars option
        wait.until(ExpectedConditions.elementToBeClickable(electricCars));
        electricCars.click();

        // wait for page load
        wait.until(ExpectedConditions.visibilityOf(pageTitle));
    }

    // open first car
    public void openFirstCar() {

        // wait for first car
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("(//li[contains(@class,'modelItem')]//img)[1]")));

        // scroll to element
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", firstCar);

        // click using javascript
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", firstCar);

        // switch to new window
        for (String win : driver.getWindowHandles()) {
            driver.switchTo().window(win);
        }
    }

    // print car details
    public void printCarDetails() {

        try {
            // get and print details
            System.out.println("\n===== CAR DETAILS =====");
            System.out.println("Name: " + carName.getText());
            System.out.println("Price: " + carPrice.getText());

        } catch (Exception e) {
            System.out.println("Unable to fetch full details");
        }
    }
}
