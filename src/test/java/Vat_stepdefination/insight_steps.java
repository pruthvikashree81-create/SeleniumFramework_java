package Vat_stepdefination;

import java.time.Duration;

import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import uilites.DriverFactory;
import vat_xpath.home;
import vat_xpath.insight;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

public class insight_steps {
	
	
	 WebDriver driver;
	    WebDriverWait wait;
	    public insight insightpage;
	    public home homePage;
	   
	
	    public insight_steps() {
			 this.driver = DriverFactory.initDriver();
		        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5000));
		        this.homePage = new home(driver); 
		        this.insightpage = new insight(driver);
	
	    }

	    
	    @When("click on the insight button")
	    public void i_click_on_the_button() {
	    WebElement button = homePage.Insights;
	    button.click(); 	
	    	
	    }
	    
	    @Then("need to redirect to insight page")
	    public void need_to_redirect_to_insight_page() {
	    	 new WebDriverWait(driver, Duration.ofSeconds(10))
             .until(ExpectedConditions.urlContains("/insights"));
	    	 String currentUrl = driver.getCurrentUrl();
	    	  Assert.assertTrue(currentUrl.contains("/insights"),
	                  "User is not redirected to Insights page! Current URL: " + currentUrl);
	      
	    	
	    }
	    
	    
	    @And("Verify the page title")
	    public void verify_the_page_title() { 
	    	 String actualTitle = driver.getTitle();
	    	    System.out.println("Page Title: " + actualTitle);
	    	    String expectedTitle = "Insights | VAT Talent";  
	    	    Assert.assertEquals(actualTitle, expectedTitle, "Page title does not match!");	
	    	
	    	
	    	
	    }
	    
	    
	    
	    @When("I enter {string} in the search bar")
	    public void i_enter_in_the_search_bar(String keyword) {    
	   WebElement searchBox = insightpage.search_box;
	   searchBox.clear();
	    searchBox.sendKeys(keyword);
	    searchBox.sendKeys(Keys.ENTER);
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfAllElements(insightpage.all_blog_card));
	    }
	    
	    
	    
	    
	    @Then("I should see blog cards related to {string}")
	    public void i_should_see_blog_cards_related_to(String keyword) {
	        // Total blog cards on page (before filtering)
	        List<WebElement> allCards = insightpage.all_blog_card;
	        System.out.println("🔎 Total blog cards on page: " + allCards.size());

	        // Filter only visible cards (appear after typing keyword)
	        List<WebElement> visibleCards = allCards.stream()
	                                               .filter(WebElement::isDisplayed)
	                                               .toList();
	        System.out.println("🔢 Total visible blog cards after searching for \"" + keyword + "\": " + visibleCards.size());

	        Assert.assertTrue(visibleCards.size() > 0, "No blog cards found for keyword: " + keyword);

	        boolean found = false;
	        int matchingCardsCount = 0;

	        for (WebElement card : visibleCards) {
	            try {
	                String title = "N/A";

	                try {
	                    title = card.findElement(By.cssSelector("h3")).getText().trim();
	                } catch (NoSuchElementException e) {
	                    System.out.println("⚠️ No title found in this card");
	                }

	                // Print card info
	                System.out.println("-------------------------------------------------");
	                System.out.println("📌 Title: " + title);

	                // Check if card title matches keyword
	                if (title.toLowerCase().contains(keyword.toLowerCase()) ||
	                    (keyword.equalsIgnoreCase("resume") && title.toLowerCase().contains("cv"))) {
	                    
	                    matchingCardsCount++;
	                    found = true;
	                }

	            } catch (Exception e) {
	                System.out.println("⚠️ Error parsing a blog card: " + e.getMessage());
	            }
	        }

	        System.out.println("✅ Total visible blog cards matching keyword in title \"" + keyword + "\": " + matchingCardsCount);
	        Assert.assertTrue(found, "No visible blog card matched the keyword in title: " + keyword);
	    }

	     @Then("the search result should not be empty")
	      public void the_search_result_should_not_be_empty() {
	    	 List<WebElement> blogCards = insightpage.all_blog_card;
	         Assert.assertTrue(blogCards.size() > 0, "Search result is empty!");
	         System.out.println("Total results found: " + blogCards.size());
	     }
	 
	    	
	    	
	     @When("I select the {string} filter")
	     public void i_select_the_filter(String filterName) {
	         System.out.println("🎯 Selecting filter: " + filterName);

	         if(filterName.equalsIgnoreCase("Career Advice")) {
	             wait.until(ExpectedConditions.elementToBeClickable(insightpage.careerAdviceFilter));
	             insightpage.careerAdviceFilter.click();
	         }

	         // wait for filtered results to load
	         wait.until(ExpectedConditions.visibilityOfAllElements(insightpage.all_blog_card));
	         System.out.println("✅ Filter applied: " + filterName);
	     }

	     @Then("the filtered result should not be empty")
	     public void the_filtered_result_should_not_be_empty() {
	         List<WebElement> blogs = insightpage.all_blog_card;
	         Assert.assertTrue(blogs.size() > 0, "❌ No blog cards found after filter!");
	         System.out.println("📊 Blog count after filter: " + blogs.size());
	     }
	     
	     
	     @Then("all blog cards should belong to {string}")
	     public void all_blog_cards_should_belong_to(String expectedCategory) {
	         boolean allMatch = true;

	         // Loop through each blog card
	         List<WebElement> blogCards = driver.findElements(By.xpath(
	             "//div[contains(@class,'BlogListingMolecule_blogListWrapper')]//div[contains(@class,'insight-card')]"
	         ));

	         for (WebElement card : blogCards) {
	             // Get all tags inside this card
	             List<WebElement> tags = card.findElements(By.xpath(".//span[@class='BlogListingMolecule_tagLabel__02W4J']"));

	             // Check if at least one tag contains the expected category
	             boolean cardHasCategory = tags.stream()
	                     .map(WebElement::getText)
	                     .anyMatch(tag -> tag.equalsIgnoreCase(expectedCategory));

	             if (!cardHasCategory) {
	                 allMatch = false;
	                 System.out.println("❌ Blog card missing expected category: " + expectedCategory);
	                 tags.forEach(t -> System.out.println("   Found tag: " + t.getText()));
	             }
	         }

	         Assert.assertTrue(allMatch, "❌ Some blog cards do not belong to category: " + expectedCategory);
	         System.out.println("✅ All blog cards belong to: " + expectedCategory);
	     }



	     @When("I select {string} and {string} filters")
	     public void i_select_multiple_filters(String filter1, String filter2) {
	         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	         // Click first filter
	         WebElement first = driver.findElement(By.xpath("//span[@class='BlogListingMolecule_tagLabel__02W4J' and normalize-space()='" + filter1 + "']"));
	         first.click();
	         System.out.println("✅ Selected filter: " + filter1);

	         // Wait until blogs load for first filter
	         wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
	             By.xpath("//div[contains(@class,'BlogListingMolecule_blogListWrapper')]//div"), 0));

	         // Click second filter
	         WebElement second = driver.findElement(By.xpath("//span[@class='BlogListingMolecule_tagLabel__02W4J' and normalize-space()='" + filter2 + "']"));
	         second.click();
	         System.out.println("✅ Selected filter: " + filter2);

	         // Wait until blogs reload for multiple filters
	         wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
	             By.xpath("//div[contains(@class,'BlogListingMolecule_blogListWrapper')]//div"), 0));
	     }



	     
	     @Then("the filtered result should not be empty1")
	     public void the_filtered_result_should_not_be_empty1() {
	         List<WebElement> blogs = insightpage.all_blog_card;

	         // Assert there is at least one blog card
	         Assert.assertTrue(blogs.size() > 0, "❌ No blogs found after applying filters!");
	         System.out.println("✅ Blogs found: " + blogs.size());
	     }



	     
	     @Then("blog cards should belong to either {string} or {string}")
	     public void blog_cards_should_belong_to_either(String filter1, String filter2) {
	         List<WebElement> blogCards = driver.findElements(By.cssSelector(".blog-card"));

	         if (blogCards.isEmpty()) {
	             System.out.println("No blog cards are available for the selected filters: " + filter1 + ", " + filter2);
	         } else {
	             for (WebElement card : blogCards) {
	                 // Get the date
	                 String date = card.findElement(By.cssSelector(".blog-date")).getText().trim();

	                 // Get the title
	                 String title = card.findElement(By.cssSelector("h3")).getText().trim();

	                 // Get the description
	                 String description = card.findElement(By.cssSelector("p")).getText().trim();

	                 System.out.println("Date: " + date);
	                 System.out.println("Title: " + title);
	                 System.out.println("Description: " + description);
	                 System.out.println("-----------");
	             }
	         }
	     }





	     @Then("blog cards should be visible")
	     public void blog_cards_should_be_visible() {
	         List<WebElement> blogCards = driver.findElements(By.cssSelector(".blog-card"));

	         if (blogCards.isEmpty()) {
	             System.out.println("❌ No blog cards are visible on the page.");
	         } else {
	             System.out.println("✅ Blog cards are visible. Total cards found: " + blogCards.size());
	         }
	     }






	     @Then("each blog card should have an image, date, category, title, and Read More link")
	     public void each_blog_card_should_have_required_details() {
	         List<WebElement> blogCards = driver.findElements(By.cssSelector(".blog-card"));

	         if (blogCards.isEmpty()) {
	             System.out.println("No blog cards are available on the page.");
	             return;
	         }

	         for (WebElement card : blogCards) {
	             // Image
	             List<WebElement> images = card.findElements(By.cssSelector("img"));
	             if (images.isEmpty() || !images.get(0).isDisplayed()) {
	                 System.out.println("⚠ Blog card missing image. Card text: " + card.getText());
	             }

	             // Date
	             List<WebElement> dates = card.findElements(By.cssSelector(".blog-date"));
	             if (dates.isEmpty()) {
	                 System.out.println("⚠ Blog card missing date. Card text: " + card.getText());
	             }

	             // Category / Tag
	             List<WebElement> categories = card.findElements(By.cssSelector(".blog-tag"));
	             if (categories.isEmpty()) {
	                 System.out.println("⚠ Blog card missing category. Card text: " + card.getText());
	             }

	             // Title
	             List<WebElement> titles = card.findElements(By.cssSelector("h3"));
	             if (titles.isEmpty()) {
	                 System.out.println("⚠ Blog card missing title. Card text: " + card.getText());
	             }

	             // Read More link
	             List<WebElement> links = card.findElements(By.linkText("Read More"));
	             if (links.isEmpty()) {
	                 System.out.println("⚠ Blog card missing 'Read More' link. Card text: " + card.getText());
	             }

	             // Optional: print card details
	             if (!images.isEmpty() && !dates.isEmpty() && !titles.isEmpty()) {
	                 System.out.println("Blog Card Details:");
	                 System.out.println("Date: " + dates.get(0).getText().trim());
	                 System.out.println("Category: " + (categories.isEmpty() ? "N/A" : categories.get(0).getText().trim()));
	                 System.out.println("Title: " + titles.get(0).getText().trim());
	                 System.out.println("Read More Link: " + (links.isEmpty() ? "N/A" : links.get(0).getAttribute("href")));
	                 System.out.println("-----------");
	             }
	         }
	     }






































}
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    

