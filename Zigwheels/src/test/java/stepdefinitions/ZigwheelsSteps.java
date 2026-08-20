package stepdefinitions;

import base.BaseTest;
import pages.*;
import io.cucumber.java.en.*;
import utils.ScreenshotUtil;

import java.util.List;

public class ZigwheelsSteps extends BaseTest {

    LoginPage loginPage;
    BikesPage bikesPage;
    ElectricCarsPage electricCarsPage;
    ReviewPage reviewPage;
    BrandPage brandPage;
    CarFilterPage carFilterPage;
    FirstElectricBike firstElectricBikes;
    ElectricBikes electricBikes;
    CarCompare carCompare;
    BikeCompare bikeCompare;

    // LOGIN
    @Given("user launches the application")
    public void launchApp() {
        loginPage = new LoginPage(driver);
    }

    @When("user performs google login")
    public void performLogin() {
        loginPage.googleLoginValidation();
    }

    @Then("login should be successful")
    public void verifyLogin() {
        ScreenshotUtil.capture(driver, "Login");
        System.out.println("\n=================================================================================");
    }

    // BIKES
    @Given("user is on bikes page")
    public void goToBikesPage() {
        bikesPage = new BikesPage(driver);
    }

    @When("user selects upcoming bikes and chooses Honda")
    public void selectHondaBikes() {
        bikesPage.goToUpcomingBikes();
        bikesPage.selectHondaManufacturer();
    }

    @Then("user should see Honda bikes under 4 lakhs")
    public void verifyHondaBikes() {
        bikesPage.getHondaBikesUnder4L();
        ScreenshotUtil.capture(driver, "Honda_Bikes");
        System.out.println("\n=================================================================================");
    }

    // ELECTRIC CARS
    @Given("user navigates to electric cars page")
    public void goToElectricCars() {
        electricCarsPage = new ElectricCarsPage(driver);
    }

    @When("user opens the first electric car")
    public void openCar() {
        electricCarsPage.goToElectricCars();
        electricCarsPage.openFirstCar();
    }

    @Then("car details should be displayed")
    public void verifyCarDetails() {
        electricCarsPage.printCarDetails();
        ScreenshotUtil.capture(driver, "ElectricCar");
        System.out.println("\n=================================================================================");
    }

    // REVIEWS
    @Given("user navigates to reviews page")
    public void goToReviews() {
        reviewPage = new ReviewPage(driver);
    }

    @When("user retrieves reviews in descending order")
    public void getReviews() {
        reviewPage.goToUserReviews();
    }

    @Then("reviews should be displayed correctly")
    public void verifyReviews() {
        List<String> reviews = reviewPage.getReviewsInDescendingOrder();
        reviewPage.printCleanReviews(reviews);
        ScreenshotUtil.capture(driver, "Reviews");
        System.out.println("\n=================================================================================");
    }

    // BRAND
    @Given("user scrolls to browse by brand")
    public void scrollToBrand() {
        brandPage = new BrandPage(driver);
        brandPage.scrollToBrowseSection();
    }

    @When("user selects BMW and chooses cruiser bikes")
    public void selectBMW() throws Exception {
        brandPage.clickBrandTab();
        brandPage.selectBMW();
        brandPage.clickCruiserBikes();
    }

    @Then("BMW cruiser bikes should be displayed")
    public void verifyBMW() {
        ScreenshotUtil.capture(driver, "BMW_Cruiser");
        System.out.println("\n=================================================================================");
    }

    // FILTER
    @Given("user navigates to cars section")
    public void goToCarsSection() {
        carFilterPage = new CarFilterPage(driver);
        carFilterPage.scrollToCarsSection();
    }

    @When("user applies filters for 9 seater, 3000cc, and price")
    public void applyFilters() {
        carFilterPage.clickSeatingCapacityTab();
        carFilterPage.selectNineSeater();
        carFilterPage.clickEngineDisplacement();
        carFilterPage.select3000Plus();
        carFilterPage.clickPriceTab();
        carFilterPage.openFirstCar();
    }

    @Then("filtered cars should be displayed")
    public void verifyFilters() {
        ScreenshotUtil.capture(driver, "FilterCars");
        System.out.println("\n=================================================================================");
    }

    // FIRST ELECTRIC BIKE
    @Given("user navigates to electric bikes page")
    public void goToEVPage() {
    	firstElectricBikes = new FirstElectricBike(driver);
    }

    @When("user searches for first electric bike")
    public void searchBike() {
    	firstElectricBikes.gotoPage();
    	firstElectricBikes.searchEVBike();
        
    }

    @Then("electric bike results should be shown")
    public void verifyEVBike() {
    		firstElectricBikes.getEBikeDetails();
    		firstElectricBikes.printingEBikeDetails();
        ScreenshotUtil.capture(driver, "ElectricBike");
        System.out.println("\n=================================================================================");
    }
    
    //ALL ELECTRIC BIKES
    @Given("user navigates to all Electric Bike Pages")
    public void goToEBike() {
    	 electricBikes=new ElectricBikes(driver);
    }
    
    @When("user searches for electric bikes")
    public void searchEBike() {
    		electricBikes.OpenEVPage();
    		electricBikes.searchEVBikes();
    }
    
    @Then("all electric bikes will be shown,printed")
    public void verifyList() {
    		electricBikes.getEBikes();
    		electricBikes.handlePopup();
    		ScreenshotUtil.capture(driver,"EVList");
    		System.out.println("\n==================================================================================");
    }
    
    //Car Comparison
    @Given("user navigates to car compare section")
    public void goToCarComparison() {
    		carCompare=new CarCompare(driver);
    		carCompare.openCompareCars();
    }
    
    @When("user select first and seconds car to compare")
    public void selectCarsToCompare() {
    		carCompare.selectCar1ToCompare();
    		carCompare.selectCar2ToCompare();
    }
    
    @Then("cars difference without common features will be listed")
    public void verifyComparison() {
    		carCompare.comparsion();
    }
    
    @And("brochure for both cars will be downloaded")
    public void downloadingBrouchre() {
    		carCompare.downloadBrochure();
    		ScreenshotUtil.capture(driver,"CarCompare");
    }
    
    //Bikes Compare
    @Given("user navigates to Bike compare section")
    public void goToBikeCompare() {
    		bikeCompare=new BikeCompare(driver);
    		bikeCompare.goToComparePage();
    }
    
    @When("user select first and seconds Bike to compare")
    public void selectBikes() {
    		bikeCompare.selectBike1();
    		bikeCompare.selectBike2();
    }
    @Then("Bikes difference without common features will be listed")
    public void compare() {
    		bikeCompare.compareSelectedBikes();
    		bikeCompare.hidingCommonFeatures();
    }
    @And("brochure for both Bike will be downloaded")
    public void downloadBrochure() {
    		bikeCompare.downloadingBrochure();
    		bikeCompare.handlePopup();
    		ScreenshotUtil.capture(driver,"BikeCompare");
    }
}
