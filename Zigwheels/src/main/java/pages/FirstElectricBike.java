package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.List;

public class FirstElectricBike {

    WebDriver driver;
    WebDriverWait wait;
    Actions action;

    public FirstElectricBike(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.action = new Actions(driver);
    }

    // locate elements using PageFactory

    @FindBy(xpath = "//span[contains(text(),'MORE')]")
    WebElement moreBtn;

    @FindBy(xpath = "//a[@data-track-label='nav-electric-vehicles']")
    WebElement eBike;

    @FindBy(xpath = "//li[contains(@class,'c-p')]//strong[@class='block']")
    WebElement searchBtn;

    @FindBy(xpath = "//div[@class='modal-content']//span[@class='icn i-b ev-sprite']")
    WebElement selectBike;

    @FindBy(xpath = "//li[contains(@class,'modelItem')]//img[1]")
    WebElement firstBike;
   
    @FindBy(xpath = "//h1")
    WebElement name;

    @FindBy(xpath = "//span[contains(text(),'Rs')]")
    WebElement price;

    public void gotoPage() {

        // wait and hover more button
        wait.until(ExpectedConditions.visibilityOf(moreBtn));
        action.moveToElement(moreBtn).perform();

        // click electric vehicles
        wait.until(ExpectedConditions.visibilityOf(eBike));
        eBike.click();
    }

    public void searchEVBike() {

        // click search button
        wait.until(ExpectedConditions.visibilityOf(searchBtn));
        searchBtn.click();

        // select bike option
        wait.until(ExpectedConditions.visibilityOf(selectBike));
        selectBike.click();
    }

    public void getEBikeDetails() {

        // wait for first bike
        wait.until(ExpectedConditions.visibilityOf(firstBike));
    

        // scroll to element
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", firstBike);

        // click using js
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", firstBike);

        // switch window
        for (String win : driver.getWindowHandles()) {
            driver.switchTo().window(win);
        }
    }
    

    public void printingEBikeDetails() {

        try {
            // print bike details
            System.out.println("\n=====ELECTRIC BIKE DETAILS =====");
            System.out.println("Name: " + name.getText());
            System.out.println("Price: " + price.getText());
        } catch (Exception e) {
            System.out.println("Unable to fetch Full Data");
        }
    }
}
