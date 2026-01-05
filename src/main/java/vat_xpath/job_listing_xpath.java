package vat_xpath;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import java.util.List;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class job_listing_xpath {
	
	@FindBy(xpath="//div[contains(@class,'JobListingMolecule_filters')]//input[@placeholder='Search Job Title']")
	public WebElement search_box_input;
	
	
	@FindBy(xpath="//div[contains(@class,'JobListingMolecule_filters')]//button[normalize-space()='Location']")
	public WebElement location_dropdown;
	
	@FindBy(xpath="//div[contains(@class,'JobListingMolecule_filters')]//button[normalize-space()='Employment Type']")
	public WebElement Employment_type_dropdown;
	
	@FindBy(xpath="//div[contains(@class,'JobListingMolecule_filters')]//button[normalize-space()='Experience Level']")
	public WebElement experince_level_dropdown;
	
	@FindBy(xpath="//div[contains(@class,'JobListingMolecule_dropdownMenu')]")
	public WebElement location_dropdown_menu;
	
	
	@FindBy(xpath="//div[contains(@class,'JobListingMolecule_jobCard__iNl0M')]")
	public List<WebElement> blog_card;
	
	
	@FindBy(xpath="//div[contains(@class,'JobListingMolecule_jobCard__iNl0M')]//h3")
	public List<WebElement> getJobTitle;
	
	@FindBy(xpath="//p[contains(@class,'JobListingMolecule_location')]")
	public List<WebElement> getJobLocation;
	
	@FindBy(xpath="//div[contains(@class,'JobListingMolecule_jobCard')]//p[not(contains(@class,'JobListingMolecule_location'))]")
	public List<WebElement> getJobDescription;
	
	
	@FindBy(xpath="//div[contains(@class,'JobListingMolecule_applyBtn')]")
	public List<WebElement> apply_button;
	
	
	
	
	
	public WebDriver driver;
	public job_listing_xpath(WebDriver driver ) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

}
}