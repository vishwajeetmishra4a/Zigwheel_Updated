package pages;
 
import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;
import org.openqa.selenium.interactions.Actions;
 
import java.time.Duration;
import java.util.List;
 
public class ElectricBikes {
 
    WebDriver driver;
    WebDriverWait wait;
    Actions action;
 
    public ElectricBikes(WebDriver driver) {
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
    @FindBy(xpath = "//li[contains(@class,'modelItem') and not(contains(@class,'hidden'))]")
    List<WebElement> bikes;
 
    @FindBy(xpath = "//h1")
    WebElement name;
 
    @FindBy(xpath = "//span[contains(text(),'Rs')]")
    WebElement price;
    
    @FindBy(xpath = "//span[@class='close']")
    WebElement closeBtn;
 
    public void OpenEVPage() {
 
        // wait and hover more button
        wait.until(ExpectedConditions.visibilityOf(moreBtn));
        action.moveToElement(moreBtn).perform();
 
        // click electric vehicles
        wait.until(ExpectedConditions.visibilityOf(eBike));
        eBike.click();
    }
 
    public void searchEVBikes() {
 
        // click search button
        wait.until(ExpectedConditions.visibilityOf(searchBtn));
        searchBtn.click();
 
        // select bike option
        wait.until(ExpectedConditions.visibilityOf(selectBike));
        selectBike.click();
    } 
 
    public void getEBikes() {
    	 
        // wait for list of bikes
        wait.until(ExpectedConditions.visibilityOfAllElements(bikes));
 
        for (WebElement bike : bikes) {
 
            try {
                // get bike name
                String bikeName = bike.findElement(By.xpath(".//a[contains(@class,'ht-name')]")).getText();
 
                // get price
                String priceValue = bike.findElement(By.xpath(".//span[@title=' Ex-Showroom Price']")).getText();
                
                String numericPart = priceValue.replace("₹", "").replace("Lakh", "").trim();
 
                // parse as double
                double priceLakh = Double.parseDouble(numericPart);
 
                
                System.out.println("Bike Name: " + bikeName);
                System.out.println("Price: Rs " + priceLakh + " Lakh");
               
                System.out.println("----------------------------");
                
 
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