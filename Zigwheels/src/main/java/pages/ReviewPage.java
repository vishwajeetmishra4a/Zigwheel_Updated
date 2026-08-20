package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.*;

public class ReviewPage {

    WebDriver driver;
    WebDriverWait wait;

    public ReviewPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // locate elements using PageFactory

    @FindBy(xpath = "//span[contains(text(),'NEWS & REVIEWS')]")
    WebElement menu;

    @FindBy(xpath = "//a[@data-track-label='nav-user-reviews']")
    WebElement userReviews;

    @FindBy(xpath = "//h1[contains(text(),'User Reviews')]")
    WebElement pageTitle;

    @FindBy(xpath = "//div[contains(@class,'review')]//p | //div[contains(@class,'review')]//h3")
    List<WebElement> reviews;

    // navigate to user reviews page
    public void goToUserReviews() {

        // hover on menu
        wait.until(ExpectedConditions.visibilityOf(menu));
        new Actions(driver).moveToElement(menu).perform();

        // click user reviews option
        wait.until(ExpectedConditions.elementToBeClickable(userReviews));
        userReviews.click();

        // wait for page load
        wait.until(ExpectedConditions.visibilityOf(pageTitle));
    }

    // get reviews and sort descending
    public List<String> getReviewsInDescendingOrder() {

        List<String> reviewList = new ArrayList<>();

        // wait for reviews list
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.xpath("//div[contains(@class,'review')]//p | //div[contains(@class,'review')]//h3")));

        for (WebElement review : reviews) {

            String text = review.getText().trim();

            if (!text.isEmpty()) {
                reviewList.add(text);
            }
        }

        // sort descending
        Collections.sort(reviewList, Collections.reverseOrder());

        return reviewList;
    }

    // print cleaned reviews
    public void printCleanReviews(List<String> reviewsList) {

        System.out.println("\n===== USER REVIEWS (DESCENDING ORDER) =====\n");

        int count = 1;

        for (String review : reviewsList) {

            // remove extra spaces
            String cleanReview = review.replaceAll("\\s+", " ").trim();

            // limit length
            if (cleanReview.length() > 200) {
                cleanReview = cleanReview.substring(0, 200) + "...";
            }

            System.out.println("Review " + count + ":");
            System.out.println(cleanReview);
            System.out.println("----------------------------------------");

            count++;
        }
    }
}
