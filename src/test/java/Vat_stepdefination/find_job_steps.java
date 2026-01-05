package Vat_stepdefination;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import uilites.DriverFactory;
import vat_xpath.contact_xpath;
import vat_xpath.find_job_xpath;
import vat_xpath.home;

public class find_job_steps {
	
	 WebDriver driver;
	    WebDriverWait wait;
	    public home homePage;
	    public find_job_xpath find_job;
	    
	    
	    
	    public find_job_steps(){
			 this.driver = DriverFactory.initDriver();
		        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5000));
		        this.homePage = new home(driver); 
		        this.find_job = new find_job_xpath(driver);
	
	    }
	
	 @Given("I launch the browser and open the VAT Talent Find a Job")
	public void i_launch_the_browser_and_open_the_vat_talent_find_a_job() {
		WebElement header_button =  homePage.Find_Job;
		 header_button.click(); 	 
	 }
	
	
	 @Then("verify the page title")
	    public void verify_the_page_title() throws InterruptedException {
		 Thread.sleep(3000); // delay 3 seconds
		 String expectedurl = "https://www.ragipindi.today/find-job";
		 String actualurl =driver.getCurrentUrl();
		 System.out.println(driver.getTitle());
		 Assert.assertEquals(expectedurl , actualurl);
	 }
	
	 
	 @When("I click on Search for Jobs")
	 public void i_click_on_Search_for_Jobs() {
	     // Click on the 'Search for Jobs' button
	     WebElement button = find_job.job_listing;
	     button.click();

	     // Wait until the page or a key element on the job search page is visible
	     WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	     wait.until(ExpectedConditions.urlToBe("https://www.ragipindi.today/find-job/job-listing"));

	     // Verify the URL
	     String expectedUrl = "https://www.ragipindi.today/find-job/job-listing";
	     String actualUrl = driver.getCurrentUrl();
	     Assert.assertEquals(actualUrl, expectedUrl, "Navigation to Job Search page failed");
	 }

	 @Then("I should see the {string} section")
	  public void i_should_see_the_section(String sectionTitle) {
		WebElement Title = find_job.feature_job;
	  WebElement title = Title.findElement(By.tagName("h2"));
	     WebElement description = Title.findElement(By.tagName("p"));
	 
	    System.out.println("Section Title: " + title.getText());
	    System.out.println("Section Description: " + description.getText());
	    Assert.assertTrue(!title.getText().isEmpty());
        Assert.assertTrue(!description.getText().isEmpty());
  
	 
	 
	 }

	
	 @And("I should see job cards with:")
	 public void i_should_see_job_cards_with(io.cucumber.datatable.DataTable dataTable) {
	     // Convert the DataTable into a List
	     List<String> expectedFields = dataTable.asList();
	     List<WebElement> jobCards = find_job.feature_job_cards; // all job cards

	     for (WebElement card : jobCards) {
	         System.out.println("=================================");
	         System.out.println("New Job Card Found:");
	         
	         for (String field : expectedFields) {
	             boolean isFieldPresent = false;
	             String fieldValue = "";

	             switch (field) {
	                 case "Job Title":
	                     List<WebElement> titles = card.findElements(By.tagName("h5"));
	                     if (!titles.isEmpty()) {
	                         isFieldPresent = true;
	                         fieldValue = titles.get(0).getText();
	                     }
	                     break;

	                 case "Location":
	                     List<WebElement> locations = card.findElements(By.xpath(".//div[contains(@class,'JobcardAtom_icontitle')][1]"));
	                     if (!locations.isEmpty()) {
	                         isFieldPresent = true;
	                         fieldValue = locations.get(0).getText();
	                     }
	                     break;

	                 case "Job Type":
	                     List<WebElement> jobTypes = card.findElements(By.xpath(".//div[contains(@class,'JobcardAtom_icontitle')][2]"));
	                     if (!jobTypes.isEmpty()) {
	                         isFieldPresent = true;
	                         fieldValue = jobTypes.get(0).getText();
	                     }
	                     break;

	                 case "Description":
	                     List<WebElement> descriptions = card.findElements(By.tagName("p"));
	                     if (!descriptions.isEmpty()) {
	                         isFieldPresent = true;
	                         fieldValue = descriptions.get(0).getText();
	                     }
	                     break;
	             }

	             // Assert field presence
	             Assert.assertTrue(isFieldPresent, field + " is missing in job card.");
	             
	             // Print the value
	             System.out.println(field + ": " + fieldValue);
	         }
	     }
	 }


	 @When("I click on {string}")
	 public void i_click_on(String jobTitle) {  
	     List<WebElement> jobCards = find_job.feature_job_cards; // all job cards
	     boolean cardFound = false;

	     for (WebElement card : jobCards) {
	         List<WebElement> titles = card.findElements(By.tagName("h5"));
	         if (!titles.isEmpty() && titles.get(0).getText().equalsIgnoreCase(jobTitle)) {

	             // Click the card itself since there is no <a> tag
	             card.click(); 
	             cardFound = true;
	             System.out.println("Clicked on job card: " + jobTitle);
	             break;
	         }
	     }

	     Assert.assertTrue(cardFound, "Job card with title '" + jobTitle + "' not found!");
	 }


	 @Then("I should be navigated to the job detail page")
	 public void i_should_be_navigated_to_the_job_detail_page() {
	     // Wait until URL changes or a unique element on job detail page is visible
	     WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	     wait.until(driver -> driver.getCurrentUrl().contains("/find-job/job-listing/"));

	     String currentUrl = driver.getCurrentUrl();
	     if (!currentUrl.contains("/find-job/job-listing/")) {
	         throw new AssertionError("Not on job detail page. Current URL: " + currentUrl);
	     }
	     System.out.println("Navigated successfully to job detail page: " + currentUrl);
	 }


	  @Then("verify the cta banner")
	    public void verify_the_cta_banner() {
		  WebElement ctaBanner = find_job.cta_submit_banner_title_desc;
		  WebElement title = ctaBanner.findElement(By.tagName("h2"));
		  WebElement desc = ctaBanner.findElement(By.tagName("p"));
		  System.out.println( title + " title");
		  System.out.println( desc + "desc");
		 WebElement button =  find_job.cta_banner_submit_button;
		 System.out.println(  button.isDisplayed());
		 }



	  @When("the user clicks on Submit Resume")
	    public void click_submit_resume() {
		WebElement button =  find_job.cta_banner_submit_button;  
		button.click();
		System.out.println("Clicked on Submit Resume button.");
	  }

	  @Then("the user should see the Resume Upload form")
	    public void verify_resume_upload_form() {
		 
		  String expectedUrl ="https://www.ragipindi.today/find-job/submit-resume"   ;

		  new WebDriverWait(driver, Duration.ofSeconds(20))
          .until(ExpectedConditions.urlToBe(expectedUrl));
		  String currentUrl = driver.getCurrentUrl();
		  System.out.println("Current URL: " + currentUrl);
	Assert.assertEquals(expectedUrl, currentUrl); 
		  
	  }


	  @Then("I should see the heading {string}")
	    public void i_should_see_the_heading(String expectedHeading) {
		   WebElement section = find_job.Loop_animation_title_desc;
		   ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", section);
		 WebElement actual_title = section.findElement(By.tagName("h2"));
		 WebElement desc=  section.findElement(By.tagName("p"));
		 Assert.assertEquals(expectedHeading,actual_title);	  	  
	  }
	  
	  
	  @And("I should see the description {string}")
	    public void i_should_see_the_description(String expectedDescription) {
		  WebElement section = find_job.Loop_animation_title_desc; 
		  WebElement desc=  section.findElement(By.tagName("p"));
		  Assert.assertEquals(expectedDescription,desc);	
	  }
	  
	
	
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  

}
	          
	          
	          
	          
	          
	          
	          
	          
	          
	          
	          
	          
	          
