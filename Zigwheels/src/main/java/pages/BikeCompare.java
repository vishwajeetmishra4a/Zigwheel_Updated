package pages;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;
import org.openqa.selenium.interactions.Actions;

public class BikeCompare {

	WebDriver driver;
	WebDriverWait wait;
	Actions actions;
	
	public BikeCompare(WebDriver driver) {
		this.driver=driver;
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		this.actions=new Actions(driver);
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//span[contains(text(),'NEW BIKES')]")
	WebElement NewBike;
	
	@FindBy(xpath="//li//a[contains(text(),'Bike Comparisons')]")
	WebElement BikeCompare;
	
	@FindBy(xpath="//div[@Class='txt-c mt-10 mb-15']//a[contains(text(),'Add Bike 1')]")
	WebElement AddBike1;
	
	@FindBy(xpath="//div[@class='ngp-inw rel']//input[@placeholder='Search Brand/Model']")
	WebElement WriteBike1;
	
	@FindBy(xpath="//div[@id='modelDropDownList-cm']//a[contains(text(),'Royal Enfield Classic 350')]")
	WebElement SelectBike1Model;
	
	@FindBy(xpath="//div[@id='variantDropDownList-cm']//span[contains(text(),'Heritage Premium ')]")
	WebElement SelectBike1Varient;
	
	@FindBy(xpath="//div[@Class='txt-c mt-10 mb-15']//a[contains(text(),'Add Bike 2')]")
	WebElement AddBike2;
	
	@FindBy(xpath="//div[@class='ngp-inw rel']//input[@placeholder='Search Brand/Model']")
	WebElement WriteBike2;
	
	@FindBy(xpath="//div[@id='modelDropDownList-cm']//a[contains(text(),'Jawa 350')]")
	WebElement SelectBike2Model;
	
	@FindBy(xpath="//div[@id='variantDropDownList-cm']//span[contains(text(),'Chrome - Alloy Wheel ')]")
	WebElement SelectBike2Varient;
	
	@FindBy(xpath="//div[@class='col-sm-12 txt-c clr']//a[contains(text(),'Compare Bikes')]")
	WebElement compareBtn;
	
	@FindBy(xpath="//span[@class='fnt-14 rmec jr-m c-p']//span[contains(text(),'Read More')]")
	WebElement ReadMore;
	
	@FindBy(xpath="//li[@class='col-md-4']//span//input[@id='commonBox']")
	WebElement CommonBtn;
	
	@FindBy(xpath="//span[@title='Download Yamaha R15 V4 M Icon Performance Brochure']")
	WebElement Bike1Brochure;
	
	@FindBy(xpath="//span[@title='Download BMW G 310 RR STD Brochure']")
	WebElement Bike2Brochure;
	
	@FindBy(xpath="//span[@class='close']")
	WebElement closeBtn;
	
	
	public void goToComparePage() {
		wait.until(ExpectedConditions.visibilityOf(NewBike));
		actions.moveToElement(NewBike).perform();
		wait.until(ExpectedConditions.visibilityOf(BikeCompare)).click();
	}
	
	public void selectBike1() {
		wait.until(ExpectedConditions.visibilityOf(AddBike1)).click();
	//	wait.until(ExpectedConditions.visibilityOf(WriteBike2)).sendKeys("Yamaha R15 V4");
		wait.until(ExpectedConditions.visibilityOf(SelectBike1Model)).click();
		wait.until(ExpectedConditions.visibilityOf(SelectBike1Varient)).click();
	}
	
	public void selectBike2() {
		wait.until(ExpectedConditions.visibilityOf(AddBike2)).click();
		//wait.until(ExpectedConditions.visibilityOf(WriteBike2)).sendKeys("Royal Enfield Himalayan 450");
		wait.until(ExpectedConditions.visibilityOf(SelectBike2Model)).click();
		wait.until(ExpectedConditions.visibilityOf(SelectBike2Varient)).click();
	}
	
	public void compareSelectedBikes() {
		wait.until(ExpectedConditions.visibilityOf(compareBtn)).click();
		
	}
	
	public void hidingCommonFeatures() {
		wait.until(ExpectedConditions.visibilityOf(ReadMore)).click();
		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", CommonBtn);
		CommonBtn.click();
		//wait.until(ExpectedConditions.visibilityOf(CommonBtn)).click();
	}
	
	public void downloadingBrochure() {
		((JavascriptExecutor)driver).executeScript("agruments[0].scrollIntoView(true);", Bike1Brochure);
		Bike1Brochure.click();
		//wait.until(ExpectedConditions.visibilityOf(Bike1Brochure));
		((JavascriptExecutor)driver).executeScript("agruments[0].scrollIntoView(true);", Bike2Brochure);
		Bike2Brochure.click();
		//wait.until(ExpectedConditions.visibilityOf(Bike2Brochure));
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
