package Vat_stepdefination;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.openqa.selenium.support.ui.ExpectedConditions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import uilites.DriverFactory;
import vat_xpath.contact_xpath;
import vat_xpath.home;

public class contact_steps {

	
	 WebDriver driver;
	    WebDriverWait wait;
	    public home homePage;
	    
	    public contact_xpath contact;
	    
	
	
	    public contact_steps() {
			 this.driver = DriverFactory.initDriver();
		        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5000));
		        this.homePage = new home(driver); 
		        this.contact = new contact_xpath(driver);
	
	
}
	    
@Given("I launch the browser and open the VAT Talent contactpage")
public void i_launch_the_browser_and_open_the_vat_talent_contactpage() {
	 WebElement contactHeader = homePage.contact_button;
	    contactHeader.click();

	    String expectedUrl = "https://www.ragipindi.today/contact-us";

	     new WebDriverWait(driver, Duration.ofSeconds(10))
	      .until(ExpectedConditions.urlToBe(expectedUrl));

	        String actualUrl = driver.getCurrentUrl();
	        Assert.assertEquals(actualUrl, expectedUrl, "Contact page URL mismatch!");
	    }
	    
	    
@Then("I should see a banner with heading {string}")
public void i_should_see_a_banner_with_heading(String expectedHeading) {
	 WebElement bannerHeading = contact.banner_Title;
	 String actualHeading = bannerHeading.getText().trim();
	    Assert.assertEquals(actualHeading, expectedHeading);	
}
	    
	    
@Then("I should see the following message:")
public void i_should_see_the_following_message(String expectedMessage) {
	 WebElement bannerMessage = contact.banner_disc;
	 String actualMessage = bannerMessage.getText().trim();
	    Assert.assertEquals(actualMessage, expectedMessage.trim(), "Banner message mismatch!");

	
}
	    
@When("I fill the contact form with:")
public void i_fill_the_contact_form_with(DataTable dataTable) {
    List<String> values = dataTable.asList();

    // Fill text fields
    contact.full_name.sendKeys(values.get(0)); // Name
    contact.email.sendKeys(values.get(1));     // Email
    contact.phone_numb.sendKeys(values.get(2)); // Phone

    // Select subject from dropdown
    contact.subject_dropdown.click();
    contact.Subject_For_Job_Seekers.click(); // or dynamic selection if needed

    // Message field
    contact.message.sendKeys(values.get(3));

    // Privacy policy checkbox
    contact.mandatory_box.click();

    // Handle reCAPTCHA
    driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@title='reCAPTCHA']")));
    driver.findElement(By.xpath("//div[@class='recaptcha-checkbox-border']")).click();
    driver.switchTo().defaultContent();

    // Submit form
    contact.submit_button.click();
}
  

@Then("I should see a confirmation message or success alert")
public void i_should_see_a_confirmation_message_or_success_alert() {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    WebElement confirmationMessage=contact.Thankyou_message;
     wait.until(ExpectedConditions.visibilityOf(confirmationMessage));
     String messageText = confirmationMessage.getText().trim();
     Assert.assertFalse(messageText.isEmpty());


}
	    
}
