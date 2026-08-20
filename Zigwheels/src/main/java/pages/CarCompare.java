package pages;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;
import org.openqa.selenium.interactions.Actions;


public class CarCompare {
	
	WebDriver driver;
	WebDriverWait wait;
	Actions actions;
	
	public CarCompare(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		this.actions=new Actions(driver);
	}
	
	@FindBy(xpath="//span[contains(text(),'NEW CARS')]")  
	WebElement NewCar;
	
	@FindBy(xpath="//a[contains(text(),'Car Comparisons')]")
	WebElement CarCompare;
	
	@FindBy(xpath="//a[@class='c-change sprite_comp pull-right changeCar' and @data-track-label='change-car']")
	WebElement ChangeCar1;
	
	@FindBy(xpath="//div[@class='col-sm-4 col-xs-6 com-m-w']//a[@id='addCar1']")
	WebElement AddCar1;
	
	@FindBy(xpath="//div[@id='modelDropDownList-cm']//li//a[contains(text(),'Tata Punch')]")
	WebElement selectCar1Brand;
	
	@FindBy(xpath="//div[@id='variantDropDownList-cm']//span[contains(text(),'Pure')]")
	WebElement selectCar1Varient;
	
	@FindBy(xpath="//div[@class='col-sm-4 col-xs-6 com-m-w']//a[@id='addCar2']")
	WebElement AddCar2;
	
	@FindBy(xpath="//div[@class='ngp-dropdown-content']//input[@id='modelSearch-cm']")
	WebElement WriteCar2Brand;
	
	@FindBy(xpath="//div[@id='modelDropDownList-cm']//li//a[contains(text(),'Maruti Brezza')]")
	WebElement SelectCar2Brand;
	
	@FindBy(xpath="//div[@id='variantDropDownList-cm']//span[@data-name='Vxi CNG']")
	WebElement selectCar2Varient;
	
	@FindBy(xpath="//div[@class='col-sm-12 txt-c clr']//a[@data-track-label='compare-button']")
	WebElement compareBtn;
	
	@FindBy(xpath="//input[@id='commonBox']")
	WebElement checkBox;
	
	@FindBy(xpath="//div[@class='col-lg-12 col-md-12 ']//span[@class='nm-decBtn zw-mp-roadButton' and @title='Download Tata Punch Pure Brochure']")
	WebElement Car1Brochure;
	
	@FindBy(xpath="//span[@title='Download Mahindra Scorpio S Brochure']")
	WebElement Car2Brochure;
	
	@FindBy(xpath = "//span[@class='close']")
    WebElement closeBtn;
	
	@FindBy(xpath="//div[@class='modal-content model-box-content']")
	WebElement frame1;
	
	
	public void openCompareCars() {
		wait.until(ExpectedConditions.visibilityOf(NewCar));
		actions.moveToElement(NewCar).perform();
		
		wait.until(ExpectedConditions.visibilityOf(CarCompare));
		CarCompare.click();
		
	}
	
	public void selectCar1ToCompare() {
		wait.until(ExpectedConditions.visibilityOf(AddCar1)).click();
		((JavascriptExecutor)driver).executeScript("arguments[1].scrollIntoView(true);", selectCar1Brand);
		wait.until(ExpectedConditions.visibilityOf(selectCar1Brand)).click();
		wait.until(ExpectedConditions.visibilityOf(selectCar1Varient)).click();
		((JavascriptExecutor)driver).executeScript("arguments[1].scrollIntoView(true);", selectCar1Varient);
		
	}
	
	public void selectCar2ToCompare() {
		wait.until(ExpectedConditions.visibilityOf(AddCar2)).click();
		
		wait.until(ExpectedConditions.visibilityOf(WriteCar2Brand)).sendKeys("Maruti Brezza");
		actions.sendKeys("Mahindra Thar");
		
		wait.until(ExpectedConditions.visibilityOf(SelectCar2Brand)).click();
		((JavascriptExecutor)driver).executeScript("arguments[2].scrollIntoView(true)", SelectCar2Brand);
		wait.until(ExpectedConditions.visibilityOf(selectCar2Varient)).click();
		((JavascriptExecutor)driver).executeScript("arguments[2].scrollIntoView(true);", selectCar2Varient);
		
		
		wait.until(ExpectedConditions.visibilityOf(compareBtn)).click();
	}
	
	public void comparsion() {
		//wait.until(ExpectedConditions.visibilityOf(checkBox)).click();
		//Scroll through the Page and Locate the CheckBox then Click on the CheckBox
		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", checkBox);
		checkBox.click();
		
	}
	
	public void downloadBrochure() {
		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", Car1Brochure);
		Car1Brochure.click();
		System.out.println("Car 1 Brochure Downloaded");
		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", Car2Brochure);
		//wait.until(ExpectedConditions.visibilityOf(Car1Brochure)).click();
		//wait.until(ExpectedConditions.visibilityOf(Car2Brochure)).click();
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
