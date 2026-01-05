package Vat_stepdefination;

import org.openqa.selenium.By;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import uilites.DriverFactory;
import vat_xpath.home;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import uilites.ConfigReader;

public class homePage_steps {
	
	
	 WebDriver driver;
	    WebDriverWait wait;
	   
	    public home homePage;
	
	
	 public homePage_steps() {
		 this.driver = DriverFactory.initDriver();
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5000));
	        this.homePage = new home(driver);
	 }
	

	    @Given("I launch the browser and open the VAT Talent homepage")
	    public void i_launch_the_browser_and_open_the_vat_talent_homepage() {
	        // Initialize the browser
	        driver = DriverFactory.initDriver();
	        String baseUrl = ConfigReader.getProperty("baseUrl");
            driver.get(baseUrl);
            
            System.out.println("Browser launched and VAT Talent homepage opened");
        }

	        // Load the URL from config.properties
	     
	    
	 
	    @Then("the page title should be {string}")
	    public void the_page_title_should_be(String expectedTitle) {
	        String actualTitle = driver.getTitle();
	        System.out.println("Actual Page Title: " + actualTitle);
	        Assert.assertEquals(actualTitle, expectedTitle, "Page title mismatch!");
	    }	 
	 
	 
	    @And("the main headline should be {string}")
	    public void the_main_headline_should_be(String expectedHeadline) {
	    //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));	
	    	String actualHeadline = homePage.Banner_Title.getText();
	    	System.out.println("Actual headline text: " + actualHeadline);
	    Assert.assertEquals(actualHeadline, expectedHeadline);
	    }
	 
	    @And("the subtitle should contain {string}")
	    public void the_subtitle_should_contain(String expectedSubtitle) {
	    	String actualsubTitle =  homePage.banner_subTitle.getText();
	    	System.out.println("Actual subtitle text: " + actualsubTitle);
	    	Assert.assertEquals(actualsubTitle, expectedSubtitle);
	    }
	 
	    @And("the top navigation should contain:")
	    public void the_top_navigation_should_contain(DataTable expectedNavItemsTable) {
	    	 List<String> expectedItems = expectedNavItemsTable.asList();
	    	 List<String> actual = new ArrayList<>();
	    	
	    	 for (WebElement navItem : homePage.Header_navigation) {
	    	    	actual.add(navItem.getText().trim());
	    	    }

	        System.out.println("Expected nav items: " + expectedItems);
	        System.out.println("Actual nav items: " + actual);

	        // Assert both lists match
	        Assert.assertEquals(actual, expectedItems, "Top navigation items do not match!");
	    }
	    
	 
	 
	    @And("the contact button should be visible and clickable")
	    public void the_contact_button_should_be_visible_and_clickable() {
	    	
	    	 homePage.contact_button.click();

	    	    // Wait until URL contains /contact-us
	    	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	    	    wait.until(ExpectedConditions.urlContains("/contact-us"));

	    	    // Validate the URL
	    	    String currentUrl = driver.getCurrentUrl();
	    	    System.out.println("Navigated to URL: " + currentUrl);
	    	    Assert.assertTrue(currentUrl.contains("/contact-us"), "Navigation to Contact page failed.");
	    	}	
	    	
	    
	    @When("I click on the {string} link in the top navigation")
	    public void click_specific_menu_item(String menuName) {
	    	
	    	switch (menuName) {
	        case "Find a Job":
	            homePage.Find_Job.click();
	       String currentUrl = driver.getCurrentUrl();	  
		    String ActualUrl="https://www.ragipindi.today/find-job";
		    	
		     Assert.assertEquals(currentUrl, ActualUrl); 	
	              break;
	        case "Hire Talent":
	            homePage.Hire_Talent.click();
	            break;
	        case "About":
	            homePage.About.click();
	            break;
	        case "Insights":
	            homePage.Insights.click();
	            break;
	        case "Contact":
	            homePage.contact_button.click();
	            break;
	        default:
	            Assert.fail("No such menu item: " + menuName);
	    }
	    	
	    }


	    @Then("I am redirected to the Find a Job page")
	    public void i_am_redirected_to_the_find_a_job_page() {
	    	 String currentUrl = driver.getCurrentUrl();
	    	  
	    	 String ActualUrl="https://www.ragipindi.today/find-job";
	    	
	     Assert.assertEquals(currentUrl, ActualUrl); 	 
	    }


	      @Then("the block with title {string} should be visible") 
	      public void the_block_with_title_should_be_visible(String title) {
	    	 
	    	  WebElement titleElement = null;
	    	  ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", homePage.Find_oppor_title);  
	    	  String atcual_title = homePage.Find_oppor_title.getText();
	    	  System.out.println(atcual_title);
	    	  
	    	 
	    	    System.out.println("Actual title found: " + atcual_title);
	       Assert.assertEquals(atcual_title, title);  
	    	  
	      }
	    	  
	      @And("it should contain description:")
	      public void it_should_contain_description(String description) {
	          String actualDesc = homePage.Find_desc.getText().trim().replaceAll("\\s+", " ");
	          String expectedDesc = description.trim().replaceAll("\\s+", " ");

	          System.out.println("Actual: " + actualDesc);
	          System.out.println("Expected: " + expectedDesc);

	          Assert.assertEquals(actualDesc, expectedDesc, "Description text does not match.");
	      }


	  @And("it should contain a button with text {string}")
	    public void it_should_contain_a_button_with_text(String buttonText) {
		  WebElement button = homePage.Find_Button ;
		  
		  Assert.assertTrue(button.isDisplayed());
	  }

	  @And("click the {string} button functionality")
	  public void click_the_button_functionality(String buttonText) {
		  WebElement button = homePage.Find_Button ;
		  button.click();
		  String currentUrl = driver.getCurrentUrl();
		  System.out.println(currentUrl);
		  
	  }

	  
	  @Then("the title should be as {string} should be visible")
	  public void the_title_should_be_visible(String expectedTitle) {
		String title = homePage.Need_title.getText();
		System.out.println(title);
		Assert.assertEquals(title,expectedTitle);
		  
	  }

	  @And("it should contain description as follow:")
	  public void it_should_contain_description_as_follow(String expectedDescription) {
		  String actualDescription = homePage.Find_desc.getText();

		    // Normalize whitespace: replace all whitespace (spaces, newlines, tabs) with a single space and trim
		    String normalizedExpected = expectedDescription.replaceAll("\\s+", " ").trim();
		    String normalizedActual = actualDescription.replaceAll("\\s+", " ").trim();

		    System.out.println("Expected: " + normalizedExpected);
		    System.out.println("Actual  : " + normalizedActual);
	  }

	  
	  @And("it should contain a button with text as {string}")
	  public void it_should_contain_a_button_with_text_as(String buttonText) {
		  String button = homePage.need_button.getText();  
		 System.out.println(button);   
	  }
	  

	  @And("check the functionality {string} of button")
	  public void check_the_functionality_of_button(String buttonText) { 
		  WebDriver driver = DriverFactory.getDriver();
		  
		  WebElement button =  homePage.need_button;
		button.click();
		String expectedUrl = "https://www.ragipindi.today/hire-talent";
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.urlToBe(expectedUrl));
		
	    String currentUrl = driver.getCurrentUrl();

	    Assert.assertEquals(currentUrl, expectedUrl, "URL after clicking '" + buttonText + "' button did not match");
	}
	  
	  
	  @Then("I should see the section title {string}")
	  public void i_should_see_the_section_title(String expectedTitle) {
	      WebElement sectionTitle = homePage.Why_employers;
	      String actualTitle = sectionTitle.getText().replaceAll("\\s+", " ").trim();  // Fix applied here
	      expectedTitle = expectedTitle.replaceAll("\\s+", " ").trim();                // Normalize expected text too
	      Assert.assertEquals(actualTitle, expectedTitle, "Section title mismatch");

	      WebElement sectiondesc = homePage.Why_emp_desc;
	      String actualDesc = sectiondesc.getText().replaceAll("\\s+", " ").trim();    // Optional: normalize description too
	      String expectedDesc = "We combine smart recruitment strategy with a human approach — delivering results that are timely, relevant, and built on trust. Our process blends people-first service with the latest AI-driven tools and screening technology — enhancing efficiency without ever replacing the personal connection.";
	      Assert.assertEquals(actualDesc, expectedDesc, "Section description mismatch");
	  }

	  
	  @And("each card should have:")
	  public void each_card_should_have(io.cucumber.datatable.DataTable dataTable) {
		  
		  List<Map<String, String>> expectedCards = dataTable.asMaps(String.class, String.class);  
		  
		  List<WebElement> icon= homePage.icon_homepage;
		  List<WebElement> title = homePage.card_title_homepage;
		  List<WebElement> desc = homePage.card_desc_homepage;
		  
		  Assert.assertEquals(expectedCards.size(), title.size());
		  for (int i = 0; i < expectedCards.size(); i++) {
			  Map<String, String> expectedCard = expectedCards.get(i);

		        // 1. Check icon presence
		        boolean isIconExpected = Boolean.parseBoolean(expectedCard.get("Icon Present"));
		        boolean isIconDisplayed = icon.get(i).isDisplayed();
		        Assert.assertEquals(isIconDisplayed, isIconExpected, "Icon visibility mismatch at card " + i);

		        // 2. Validate title match
		        String actualTitle = title.get(i).getText().trim();
		        String expectedTitle = expectedCard.get("Title").trim();
		        Assert.assertEquals(actualTitle, expectedTitle, "Title mismatch at card " + i);

		        // 3. Check if description contains expected text
		        String actualDesc = desc.get(i).getText().toLowerCase();
		        String expectedDescPart = expectedCard.get("Description Contains").toLowerCase();
		        Assert.assertTrue(actualDesc.contains(expectedDescPart),
		            "Description mismatch at card " + i + ": expected to contain '" + expectedDescPart + "'");
		    }  
			  
		  }
		  
	  @Then("the specialist section should contain {int} cards")
	  public void the_specialist_section_should_contain_cards(int expectedCardCount) {
		  List<WebElement> cards = homePage.Card_number;
		  Assert.assertEquals(cards.size(), expectedCardCount);	  	  
	  }


	  @And("each card should have a title and description")
	    public void each_card_should_have_a_title_and_description() {
		  List<WebElement> cards = homePage.spec_IT;
		  for (WebElement card : cards) {
			  WebElement title = card.findElement(By.tagName("h2"));  
			  WebElement description = card.findElement(By.tagName("p"));
			  Assert.assertTrue(title.isDisplayed());
			  Assert.assertFalse(title.getText().trim().isEmpty());
			  Assert.assertTrue(description.isDisplayed());
			  Assert.assertFalse(description.getText().trim().isEmpty());  
		  }
		  
	  }


	  @And("each card should display an image")
	    public void each_card_should_display_an_image() {
		  
		  List<WebElement> cards = homePage.Card_number;
		  for (WebElement card : cards) {
	      WebElement image = card.findElement(By.tagName("img"));  
	      Assert.assertTrue(image.isDisplayed(), "Image is not visible in card");
          String src = image.getAttribute("src");
          Assert.assertNotNull(src, "Image src is null");
          Assert.assertFalse(src.trim().isEmpty(), "Image src is empty");
		  
	  }

	  }

	  @And("the cards should include the following titles:")
	  public void the_cards_should_include_the_following_titles(DataTable dataTable) {
	      List<String> expectedTitles = dataTable.asList();
	      List<WebElement> cards = homePage.Card_number;  // Assumes this returns all card elements

	      List<String> actualTitles = new ArrayList<>();

	      for (WebElement card : cards) {
	          WebElement title = card.findElement(By.tagName("h5"));
	          WebElement description = card.findElement(By.tagName("p"));

	          // UI validations
	          Assert.assertTrue(title.isDisplayed(), "Title not displayed");
	          Assert.assertFalse(title.getText().trim().isEmpty(), "Title is empty");
	          Assert.assertTrue(description.isDisplayed(), "Description not displayed");
	          Assert.assertFalse(description.getText().trim().isEmpty(), "Description is empty");

	          // Collect title text
	          actualTitles.add(title.getText().trim());
	      }

	      // Compare expected vs actual titles
	      for (String expectedTitle : expectedTitles) {
	          Assert.assertTrue(actualTitles.contains(expectedTitle), "Missing expected title: " + expectedTitle);
	      }
	  }


















}

		  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  
	  

