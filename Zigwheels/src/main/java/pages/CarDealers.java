package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class CarDealers {
	
	WebDriver driver;
	Actions action;
	WebDriverWait wait;
	
	public CarDealers(WebDriver driver) {
		this.driver=driver;
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		this.action=new Actions(driver);
		
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//span[contains(text(),'NEW CARS')]")
	WebElement NewCar;
	
	@FindBy(xpath="//a[contains(text(),'Car Dealers')]")
	WebElement CarDealer;
	
	@FindBy(xpath="//a[@title='BYD Car Showrooms']")
	WebElement Brand;
	
	@FindBY()
	WebElement
	

}
