package vat_xpath;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class find_job_xpath {
	
	
	
	
	@FindBy(xpath="//a[@href='/find-job/job-listing']//span[@class='VATButtonAtom_text__vqAPd']")
	  public WebElement job_listing;
	
	@FindBy(xpath="//div[contains(@class,'FeaturedJobMolecule_featuredJobsTitlearea')]")
	  public WebElement feature_job;
	
	@FindBy(xpath="//div[contains(@class,'JobcardAtom_card')]")
	public 	List<WebElement> feature_job_cards;
	
	
	@FindBy(xpath="//div[contains(@class,'JobcardAtom_icontitle')]")
	public List<WebElement> cards_icons;
	
	@FindBy(xpath="//div[contains(@class,'SubmitCTAMolecule_ctaContent')]")
	public WebElement cta_submit_banner_title_desc;
	
	@FindBy(xpath="//a[contains(@class,'VATButtonAtom_button') and @href='/find-job/submit-resume']")
	public WebElement cta_banner_submit_button;
	
	@FindBy(xpath="//div[contains(@class,'HowItWorksMolecule_esgBlockHead') ]")
	public WebElement Loop_animation_title_desc;
	
	@FindBy(xpath="//div[contains(@class,'HowItWorksMolecule_icon__dgxc_')]")
	public List<WebElement> loop_non_active_icon;
	
	@FindBy(xpath="//div[contains(@class,'HowItWorksMolecule_activeIcon')]")
	public WebElement loop_active_icon;
	
	@FindBy(xpath="//div[contains(@class,'HowItWorksMolecule_esgBlockAreaRight__Box')]")
	public WebElement right_card;
	
	@FindBy(xpath="//button[@class='HowItWorksMolecule_prevButton__fSfWW']//*[name()='svg']")
	public WebElement preview_button;
	
	@FindBy(xpath="//button[@class='HowItWorksMolecule_nextButton__p13hN']")
	public WebElement next_button;
	
	@FindBy(xpath="//div[contains(@class,'FaqMolecule_faqWrapper')]//h2")
	public WebElement faq_title;
	
	@FindBy(xpath="//button[contains(@class,'FaqMolecule_faqQuestion')]")
	public List<WebElement> question_list;
	
	@FindBy(xpath="//span[contains(@class,'FaqMolecule_chevronIcon')]")
	public List<WebElement> arrow_dropdown;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public WebDriver driver;
	public find_job_xpath(WebDriver driver ) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
}
