package Vat_stepdefination;

import java.time.Duration;
import java.util.List;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import uilites.DriverFactory;
import vat_xpath.about_xpath;
import vat_xpath.find_job_xpath;
import vat_xpath.home;

public class about_steps {
	
	
	WebDriver driver;
    WebDriverWait wait;
    public home homePage;
    public about_xpath about;
    
    
    public about_steps() {
		 this.driver = DriverFactory.initDriver();
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5000));
	        this.homePage = new home(driver);
	        this.about = new about_xpath(driver);
	        		
    }
	
	
	
    @Given("I click on about button")
    public void clickOnAboutButton() {
    WebElement button = homePage.About;
    button.click();
    	
    	
    	
    }
	
    @Then("I should see the main heading {string}")
    public void verifyMainHeading(String expectedHeading) {
    	WebElement Title= about.banner_title;
    	
    	Assert.assertTrue(Title.isDisplayed());
    	
    }
	
	
	
    @Then("I should see the subheading {string}")
    public void verifySubheading(String expectedSubheading) {
        WebElement subheading = about.banner_desc_Learn_how;
        String actualSubheading = subheading.getText().trim();

        System.out.println("Actual Subheading: [" + actualSubheading + "]");
        Assert.assertEquals(actualSubheading, expectedSubheading, "Subheading does not match");
    }

    @Then("I should see the description of {string}")
    public void verifyDescription(String expectedDescription) {
        WebElement description = about.banner_desc_VAT_Talent;
        String actualDescription = description.getText().trim();

        System.out.println("Actual Description: [" + actualDescription + "]");
        Assert.assertEquals(actualDescription, expectedDescription, "Description does not match");
    }


    @Given("I scroll to the Our Story section")
    public void scrollToOurStorySection() {
    	 WebElement ourStorySection = about.our_story_all ;
    	 JavascriptExecutor js = (JavascriptExecutor) driver;
    	    js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", ourStorySection);

    	  System.out.println("Scrolled to Our Story section");
    	
    }
    
    
    @Then("I should see the heading1 {string}")
    public void verifyHeading(String expectedHeading) {
        WebElement heading = about.our_story_all;
        WebElement actualHeadingElement = heading.findElement(By.tagName("h2"));
        String actualHeading = actualHeadingElement.getText().trim();
        System.out.println("Actual Heading: [" + actualHeading + "]");
        Assert.assertEquals(actualHeading, expectedHeading, "Heading does not match");
    }

    @Then("I should see the description1 {string}")
    public void verifyDescription1(String expectedDescription) {
        WebElement description = about.our_story_all;
        WebElement actualDescElement = description.findElement(By.xpath("//span[contains(text(),'VAT Talent was founded')]"));
        String actualDescription = actualDescElement.getText().trim();
        System.out.println("Actual Description: [" + actualDescription + "]");
        Assert.assertEquals(actualDescription, expectedDescription, "Description does not match");
    }

    @Then("I should see the supporting card {string}")
    public void verifySupportingCard(String expectedCard) {
        WebElement card = about.our_story_all;
        WebElement actualCardElement = card.findElement(By.xpath("//h3[normalize-space()='AI-Driven, Human-Powered']"));
        String actualCard = actualCardElement.getText().trim();
        System.out.println("Actual Supporting Card: [" + actualCard + "]");
        Assert.assertEquals(actualCard, expectedCard, "Supporting Card does not match");
    }

  
    @Given("I scroll to the {string} section")
    public void scrollToSection(String sectionName) {
    	 WebElement section  = about.Our_mission;
    	 JavascriptExecutor js = (JavascriptExecutor) driver;
 	    js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", section);
	  	
    }
    

    @Then("I should see the heading2 {string}")
    public void verifyMissionHeading(String expectedHeading) {
        WebElement headingElement = about.Our_mission;
        String actualHeading = headingElement.getText().trim();
        System.out.println("Actual Heading: [" + actualHeading + "]");
        Assert.assertEquals(actualHeading, expectedHeading, "Heading does not match");
    }

    @Then("I should see the description2 {string}")
    public void verifyMissionDescription(String expectedDescription) {
        WebElement descriptionElement = about.Our_mission_desc;
        String actualDescription = descriptionElement.getText().trim();
        System.out.println("Actual Description: [" + actualDescription + "]");

        // ✅ Use contains instead of exact match
        Assert.assertTrue(
            actualDescription.contains(expectedDescription),
            "Description does not contain expected text.\nExpected (part): [" 
            + expectedDescription + "]\nActual: [" + actualDescription + "]"
        );
    }

    @Then("I should see the subheading2 {string}")
    public void verifySubheading2(String expectedSubheading) {
        WebElement headingElement = about.What_Drives_Us;
        String actualHeading = headingElement.getText().trim();
        System.out.println("Actual Heading: [" + actualHeading + "]");
        Assert.assertEquals(actualHeading, expectedSubheading, "Subheading does not match");
    }

    @Then("I should see all driver cards with title and description")
    public void verifyDriverCards(io.cucumber.datatable.DataTable dataTable) {
        // Get expected titles from feature file
        List<String> expectedTitles = dataTable.asList();

        
        
    }
    
}
