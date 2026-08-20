package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class CarFilterPage {

    WebDriver driver;
    WebDriverWait wait;

    public CarFilterPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // locate elements using PageFactory

    @FindBy(xpath = "//h2[contains(text(),'Browse Cars By')]")
    WebElement carsSection;

    @FindBy(xpath = "//li[contains(@class,'browseby-seating-capacity-car-tab')]")
    WebElement seatingTab;

    @FindBy(xpath = "//a[contains(text(),'9 Seater')]")
    WebElement nineSeater;

    @FindBy(xpath = "//*[contains(text(),'Engine')]")
    WebElement engineTab;

    @FindBy(xpath = "//*[contains(text(),'3001')]")
    WebElement option3000;

    @FindBy(xpath = "//li[contains(text(),'Budget')] | //li[contains(text(),'Price')]")
    WebElement priceTab;

    @FindBy(xpath = "//li[contains(@class,'modelItem')]")
    WebElement carList;

    @FindBy(xpath = "(//li[contains(@class,'modelItem')]//img)[1]")
    WebElement firstCar;

    @FindBy(xpath = "//h1")
    WebElement pageTitle;

    // scroll to cars section
    public void scrollToCarsSection() {

        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//h2[contains(text(),'Browse Cars By')]")));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", carsSection);
    }

    // click seating capacity tab
    public void clickSeatingCapacityTab() {

        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//li[contains(@class,'browseby-seating-capacity-car-tab')]")));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].scrollIntoView({block:'center'});", seatingTab);

        try { Thread.sleep(500); } catch (Exception e) {}

        js.executeScript("arguments[0].click();", seatingTab);
    }

    // select 9 seater
    public void selectNineSeater() {

        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//a[contains(text(),'9 Seater')]")));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].scrollIntoView({block:'center'});", nineSeater);

        try { Thread.sleep(500); } catch (Exception e) {}

        js.executeScript("arguments[0].click();", nineSeater);

        // wait for next page load
        wait.until(ExpectedConditions.visibilityOf(pageTitle));
    }

    // click engine displacement
    public void clickEngineDisplacement() {

        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//*[contains(text(),'Engine')]")));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].scrollIntoView({block:'center'});", engineTab);

        try { Thread.sleep(500); } catch (Exception e) {}

        js.executeScript("arguments[0].click();", engineTab);
    }

    // select 3001cc and above
    public void select3000Plus() {

        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//*[contains(text(),'3001')]")));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].scrollIntoView({block:'center'});", option3000);

        try { Thread.sleep(500); } catch (Exception e) {}

        js.executeScript("arguments[0].click();", option3000);

        wait.until(ExpectedConditions.visibilityOf(pageTitle));
    }

    // click price tab
    public void clickPriceTab() {

        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//li[contains(text(),'Budget')] | //li[contains(text(),'Price')]")));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("arguments[0].scrollIntoView({block:'center'});", priceTab);

        try { Thread.sleep(500); } catch (Exception e) {}

        js.executeScript("arguments[0].click();", priceTab);
    }

    // open first car
    public void openFirstCar() {

        // wait for list
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//li[contains(@class,'modelItem')]")));

        // wait for first car
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("(//li[contains(@class,'modelItem')]//img)[1]")));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // scroll to element
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", firstCar);

        try { Thread.sleep(500); } catch (Exception e) {}

        // click first car
        js.executeScript("arguments[0].click();", firstCar);

        // switch window
        for (String win : driver.getWindowHandles()) {
            driver.switchTo().window(win);
        }
    }
}