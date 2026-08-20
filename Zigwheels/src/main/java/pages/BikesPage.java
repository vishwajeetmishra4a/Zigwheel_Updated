package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BikesPage {

    WebDriver driver;
    WebDriverWait wait;

    public BikesPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // locating elements using PageFactory

    @FindBy(xpath = "//span[normalize-space()='NEW BIKES']")
    WebElement newBikes;

    @FindBy(xpath = "//a[@data-track-label='nav-upcoming-bikes']")
    WebElement upcoming;

    @FindBy(xpath = "//h1[contains(text(),'Upcoming Bikes')]")
    WebElement upcomingTitle;

    @FindBy(xpath = "//a[@data-track-label='filter-by-brand' and contains(text(),'Honda')]")
    WebElement honda;

    @FindBy(xpath = "//li[contains(@class,'modelItem') and not(contains(@class,'hidden'))]")
    List<WebElement> bikes;

    @FindBy(xpath = "//span[@class='close']")
    WebElement closeBtn;

    public void goToUpcomingBikes() {

        handlePopup();

        // wait for new bikes visibility
        wait.until(ExpectedConditions.visibilityOf(newBikes));

        // scroll to element
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", newBikes);

        // hover action
        Actions actions = new Actions(driver);
        actions.moveToElement(newBikes)
                .pause(Duration.ofSeconds(2))
                .moveToElement(newBikes)
                .perform();

        // wait for upcoming clickable
        wait.until(ExpectedConditions.elementToBeClickable(upcoming));

        // click using javascript
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", upcoming);
    }

    public void selectHondaManufacturer() {

        // wait for page load
        wait.until(ExpectedConditions.visibilityOf(upcomingTitle));

        // wait for honda presence
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//a[@data-track-label='filter-by-brand' and contains(text(),'Honda')]")));

        // scroll to element
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", honda);

        // click using javascript
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", honda);
    }

    public void getHondaBikesUnder4L() {

        // wait for list of bikes
        wait.until(ExpectedConditions.visibilityOfAllElements(bikes));

        for (WebElement bike : bikes) {

            try {
                // get bike name
                String bikeName = bike.findElement(By.xpath(".//strong")).getText();

                // get price
                String priceValue = bike.getAttribute("data-price");

                double priceLakh = Double.parseDouble(priceValue) / 100000;

                // get launch date
                String launchDate = bike.findElement(
                        By.xpath(".//div[contains(text(),'Expected')]")).getText();

                // filter price less than 4 lakh
                if (priceLakh > 0 && priceLakh < 4.0) {

                    System.out.println("Bike Name: " + bikeName);
                    System.out.println("Price: Rs " + priceLakh + " Lakh");
                    System.out.println("Launch Date: " + launchDate);
                    System.out.println("----------------------------");
                }

            } catch (Exception e) {
                System.out.println("Error reading bike data");
            }
        }
    }

    public void handlePopup() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
            shortWait.until(ExpectedConditions.elementToBeClickable(closeBtn));
            closeBtn.click();
        } catch (Exception e) {
            System.out.println("No popup found");
        }
    }
}