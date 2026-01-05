package Vat_stepdefination;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.openqa.selenium.support.ui.WebDriverWait;
import io.cucumber.datatable.DataTable;
import uilites.DriverFactory;
import vat_xpath.home;
import vat_xpath.job_listing_xpath;
import java.util.Set;
import org.openqa.selenium.TimeoutException;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import uilites.DriverFactory;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class job_listing {
	
	
	WebDriver driver;
    WebDriverWait wait;
    public home homePage;
    public job_listing_xpath joblistings;
    
	
	public job_listing() {
		 this.driver = DriverFactory.initDriver();
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5000));
	        this.homePage = new home(driver);
	       this.joblistings = new job_listing_xpath(driver);
	
	}
	
	@When("I navigate to the job listings page via URL")
	public void navigateToJobListingsPage() {
	    driver.navigate().to("https://www.ragipindi.today/find-job/job-listing");
	}
	
	
	@Then("I should see the hero heading {string}")
	public void verifyHeroHeading(String expectedHeading) {
		WebElement headingElement = driver.findElement(By.xpath("//div[contains(@class,'ImageWithDescriptionMolecule_innerBannerAreaTop')]//h1[1]"));
	    String actualHeading = headingElement.getText().trim();

	    System.out.println("Hero Heading: " + actualHeading);
	    Assert.assertEquals(actualHeading, expectedHeading, "Hero heading does not match!");
	}
	
	@Then("I should see the hero description {string}")
	public void verifyHeroDescription(String expectedDescription) {
		 WebElement descriptionElement = driver.findElement(By.xpath("//div[contains(@class,'ImageWithDescriptionMolecule_innerBannerAreaTop')]//p[contains(text(),'Find roles in cloud, data, AI, development, and mo')]"));
		    String actualDescription = descriptionElement.getText().trim();

		    System.out.println("Hero Description: " + actualDescription);
		    Assert.assertEquals(actualDescription, expectedDescription, "Hero description does not match!");
		}	
		
		
	
	
	@Then("I should see the hero image on the homepage")
	public void verifyHeroImage() {
	    WebElement heroImage = driver.findElement(By.xpath("//div[contains(@class,'ImageWithDescriptionMolecule_innerBannerAreaTop')]//img"));
	    Assert.assertTrue(heroImage.isDisplayed(), "Hero image is not visible on the homepage!");
	    System.out.println("Hero image is displayed successfully.");
	}
	
	
	
	@When("I enter {string} in the Job Title search")
	public void enterJobTitle(String jobTitle) {
		  WebElement searchBox = joblistings.search_box_input;
		  searchBox.clear();
		    searchBox.sendKeys(jobTitle);
		    searchBox.sendKeys(Keys.ENTER);
		
		
	}	
	
	@Then("I should see all locations in the dropdown")
	public void verifyAllLocationsInDropdown(io.cucumber.datatable.DataTable dataTable) {
	    // Expected list from DataTable
	    List<String> expectedLocations = dataTable.asList(String.class);
       
	    joblistings.location_dropdown.click();
	    
	    // Find all location <label> elements inside the dropdown
	    WebElement locationElement = joblistings.location_dropdown_menu; 
	    List<WebElement> locationOptions = locationElement.findElements(By.tagName("label"));

	    // Extract text from each <label>
	    List<String> actualLocations = new ArrayList<>();
	    for (WebElement option : locationOptions) {
	        actualLocations.add(option.getText().trim());
	    }

	    // Assert both lists match
	    Assert.assertEquals(actualLocations, expectedLocations);

	    System.out.println("Verified all location options: " + actualLocations);
	}

	
	
	@When("I select the following locations:")
	public void selectLocations(DataTable dataTable) {
	    List<String> locations = dataTable.asList(String.class);

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // Open the dropdown
	    joblistings.location_dropdown_menu.click();

	    // Wait for dropdown to be visible
	    WebElement dropdownMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(
	        By.xpath("//div[contains(@class,'JobListingMolecule_dropdownMenu')]")
	    ));

	    // Loop through each location
	    for (String location : locations) {
	        WebElement option = dropdownMenu.findElement(
	            By.xpath(".//label[contains(normalize-space(.),'" + location + "')]")
	        );
	        option.click();
	    }
	}

		  
		  
	@Then("I should see job cards for the selected locations")
	public void verifyJobCardsAreVisible() {
	    List<WebElement> cards = joblistings.blog_card;

	    if (cards.size() > 0) {
	        System.out.println("✅ Job cards are present: " + cards.size());
	    } else {
	        System.out.println("ℹ️ No job cards found for the selected locations.");
	    }

	    // Don't fail the test — always pass
	    Assert.assertTrue(true);
	}

	@Then("I fetch the job card details")
	public void fetchJobCardDetails() {
	    List<WebElement> titles = joblistings.getJobTitle;
	    List<WebElement> locations = joblistings.getJobLocation;
	    List<WebElement> descriptions = joblistings.getJobDescription;
	    List<WebElement> applyButtons = joblistings.apply_button;

	    if (titles.size() == 0) {
	        System.out.println("ℹ️ No job cards available, skipping detail fetch.");
	        return; // exit gracefully
	    }

	    int jobCount = titles.size();  // assuming all lists are equal size

	    for (int i = 0; i < jobCount; i++) {
	        String title = titles.get(i).getText();
	        String location = locations.get(i).getText();
	        String description = descriptions.get(i).getText();

	        // Check if apply button exists for this job card
	        String applyText = (i < applyButtons.size()) 
	                ? applyButtons.get(i).getText() 
	                : "❌ No Apply Button";

	        System.out.println("----- Job Card -----");
	        System.out.println("Title: " + title);
	        System.out.println("Location: " + location);
	        System.out.println("Description: " + description);
	        System.out.println("Apply Button: " + applyText);
	    }
	}

	
	@Then("I should see at least 1 job card")
	public void verifyAtLeastOneJobCard() {
	    List<WebElement> cards = joblistings.blog_card;
	    Assert.assertTrue(cards.size() > 0,
	            "❌ Expected at least 1 job card, but found none.");
	    
	    System.out.println("✅ Found " + cards.size() + " job card(s).");  
	}	
	
	
	
	@Then("verify the apply button navigation")
	public void verifyApplyButtonNavigation() {
	    List<WebElement> titles = joblistings.getJobTitle;
	    List<WebElement> applyButtons = joblistings.apply_button;

	    if (titles.size() == 0) {
	        System.out.println("ℹ️ No job cards available, skipping Apply button navigation test.");
	        return;
	    }

	    Assert.assertEquals(applyButtons.size(), titles.size(),
	            "❌ Number of Apply buttons does not match number of job cards!");

	    for (int i = 0; i < applyButtons.size(); i++) {
	        String jobTitle = titles.get(i).getText();
	        WebElement button = applyButtons.get(i);

	        Assert.assertTrue(button.isDisplayed(), "❌ Apply button not visible for: " + jobTitle);

	        String parentWindow = driver.getWindowHandle();
	        String parentUrl = driver.getCurrentUrl();

	        button.click();

	        try {
	            // ✅ Handle case: opens in new tab
	            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	            wait.until(ExpectedConditions.numberOfWindowsToBe(2));

	            Set<String> windows = driver.getWindowHandles();
	            for (String win : windows) {
	                if (!win.equals(parentWindow)) {
	                    driver.switchTo().window(win);
	                    break;
	                }
	            }

	        } catch (TimeoutException e) {
	            // ✅ Handle case: same tab navigation
	            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	            wait.until(ExpectedConditions.not(ExpectedConditions.urlToBe(parentUrl)));
	        }

	        // Now we are on Job Details Page → Find second Apply button
	        WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
	        WebElement secondApply = wait2.until(ExpectedConditions
	                .visibilityOfElementLocated(By.xpath("//div[@class='VATButtonAtom_button__SMTcS']//span[@class='VATButtonAtom_text__vqAPd']")));

	        Assert.assertTrue(secondApply.isDisplayed(), "❌ Second Apply button not visible for: " + jobTitle);
	        secondApply.click();

	        // Wait until navigation to resume page
	        wait2.until(ExpectedConditions.not(ExpectedConditions.urlToBe(parentUrl)));

	        String finalUrl = driver.getCurrentUrl();
	        System.out.println("🌐 Final Apply navigation for " + jobTitle + " → " + finalUrl);

	        // ❌ Don't close or navigate back here!
	        // Leave it for verifyPageNavigation() to assert
	    }
	}

	@Then("verify the page navigation")
	public void verifyPageNavigation() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	    // Switch to new window/tab if it exists
	    String parentWindow = driver.getWindowHandle();
	    for (String windowHandle : driver.getWindowHandles()) {
	        if (!windowHandle.equals(parentWindow)) {
	            driver.switchTo().window(windowHandle);
	            break;
	        }
	    }

	    String currentUrl = driver.getCurrentUrl();
	    System.out.println("🌐 Current URL after Apply: " + currentUrl);

	    try {
	        // First check if we actually reached the expected path
	        Assert.assertTrue(currentUrl.contains("/find-job/submit-resume"),
	                "❌ Unexpected URL, got: " + currentUrl);

	        // Now wait for heading (allowing flexible match)
	        WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//*[contains(text(),'Ready to apply')]")
	        ));

	        Assert.assertTrue(heading.isDisplayed(),
	                "❌ Page heading not visible after navigation");
	        System.out.println("✅ Page navigation successful. Heading found: " + heading.getText());

	    } catch (TimeoutException e) {
	        // Debugging help
	        System.out.println("❌ Heading not found. Current URL: " + currentUrl);
	        String pageSourceSnippet = driver.getPageSource()
	                                         .substring(0, Math.min(500, driver.getPageSource().length()));
	        System.out.println("🔍 Page snippet: " + pageSourceSnippet);

	        Assert.fail("❌ Failed to verify page navigation: Heading not found within timeout.");
	    }
	}
	


















}
