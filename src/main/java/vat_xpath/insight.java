package vat_xpath;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class insight {
	

	
	@FindBy(xpath="//div[contains(@class,'ImageWithDescriptionMolecule_innerBanner')]//h1")
	public WebElement banner_Title;
		
	@FindBy(xpath="//div[contains(@class,'ImageWithDescriptionMolecule_innerBanner')]//p")
	public List<WebElement> banner_desc;
	
	@FindBy(xpath="//input[@placeholder='Search Blogs...']")
	public WebElement search_box;
	
	@FindBy(xpath="//span[normalize-space()='Filter']")
	public WebElement filter_box;
	
@FindBy(xpath="//span[@class='BlogListingMolecule_tagLabel__02W4J'][normalize-space()='Industry Trends & Tech Updates']")
	public WebElement filter_1_option;

@FindBy(xpath="//span[@class='BlogListingMolecule_tagLabel__02W4J'][normalize-space()='Events & Webinars']")
	public WebElement filter_2_option;

@FindBy(xpath="//span[@class='BlogListingMolecule_tagLabel__02W4J'][normalize-space()='Success Stories / Case Studies']")
	public WebElement filter_3_option;

@FindBy(xpath="//span[@class='BlogListingMolecule_tagLabel__02W4J'][normalize-space()='Career Advice']")
	public WebElement filter_4_option;

@FindBy(xpath="//span[normalize-space()='Salary & Market Insights']")
	public WebElement filter_5_option;

@FindBy(xpath="//span[normalize-space()='Hiring Advice']")
    public WebElement filter_6_option;

@FindBy(xpath = "//span[@class='BlogListingMolecule_tagLabel__02W4J'][normalize-space()='Career Advice']")
public WebElement careerAdviceFilter;

@FindBy(xpath = "//span[@class='BlogListingMolecule_tagLabel__02W4J']")
public List<WebElement> blogTags;

@FindBy(xpath="//div[contains(@class,'BlogListingMolecule_blogListWrapper')]//div")
	public  List<WebElement> all_blog_card;

	
	
		
	
	public WebDriver driver;
	public insight(WebDriver driver ) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

}
}