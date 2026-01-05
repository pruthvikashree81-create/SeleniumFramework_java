package vat_xpath;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class home {
	
	
	@FindBy(xpath="//div[contains(@class,'GlobalHeaderMolecule_logo')]//a")
	public WebElement logo;
	
	@FindBy(xpath="//div[contains(@class,'GlobalHeaderMolecule_menu')]")
	public List<WebElement> Header_navigation;
	
	@FindBy(xpath = "//ul[@class='GlobalHeaderMolecule_menu__1CRzi']//a[contains(@href, '/contact-us')]")
	public WebElement contact_button;
	
	@FindBy(xpath="//div[contains(@class,'GlobalHeaderMolecule_menu')]//a[normalize-space()='Find a Job']")
	public WebElement Find_Job;
	
	@FindBy(xpath="//div[contains(@class,'GlobalHeaderMolecule_menu')]//a[normalize-space()='Hire Talent']")
	public WebElement Hire_Talent;
	
	@FindBy(xpath="//div[contains(@class,'GlobalHeaderMolecule_menu')]//a[normalize-space()='About']")
	public WebElement About;
	
	@FindBy(xpath="//div[contains(@class,'GlobalHeaderMolecule_menu')]//a[normalize-space()='Insights']")
	public WebElement Insights;
	
	@FindBy(xpath="//div[contains(@class,'HomeBannerMolecule_homeBannerAreaTop')]//h1")
	public WebElement Banner_Title;
	
	@FindBy(xpath="//div[contains(@class,'HomeBannerMolecule_homeBannerAreaTop')]//h5")
	public WebElement banner_subTitle;
	
	@FindBy(xpath="//div[contains(@class,'JobOpertunityCardAtom_boxBlock__Left')]//h3[normalize-space()='Find Your Next Opportunity']")
	public WebElement Find_oppor_title;
	
	@FindBy(xpath="//div[contains(@class,'JobOpertunityCardAtom_boxBlock__Left')]//p[contains(text(),'Browse top IT jobs across cloud, data, AI, develop')]")
	public WebElement Find_desc;
	
	@FindBy(xpath="//a[contains(@class, 'VATButtonAtom_button') and contains(@href, 'find-job')]")
	public WebElement Find_Button;
	
	@FindBy(xpath="//div[contains(@class,'JobOpertunityCardAtom_boxBlock__Left')]//h3[normalize-space()='Need Skilled Talent? We’ve Got You']")
	public WebElement Need_title;
	
	@FindBy(xpath="//div[contains(@class,'JobOpertunityCardAtom_boxBlock__Left')]//p[contains(text(),'Whether you need permanent staff, contract support')]")
	public WebElement Need_desc;
	
	@FindBy(xpath="//a[contains(@class, 'VATButtonAtom_button') and contains(@href,'hire-talent')]")
	public WebElement need_button;
	
	@FindBy(xpath="//div[contains(@class,'HomeTrustMolecule_trustBlockArea__Head')]//h2")
	public WebElement Why_employers;
	
	@FindBy(xpath="//div[contains(@class,'HomeTrustMolecule_trustBlockArea__Head')]//p")
	public WebElement Why_emp_desc;
	
	@FindBy(xpath="//div[contains(@class,'HomeTrustCardAtom_icon')]")
	public List<WebElement> icon_homepage;
	
	@FindBy(xpath="//div[contains(@class,'HomeTrustCardAtom_textContent')]//h5")
	public List<WebElement>  card_title_homepage;
	
	@FindBy(xpath="//div[contains(@class,'HomeTrustCardAtom_textContent')]//p")
	public List<WebElement> card_desc_homepage;
	
	@FindBy(xpath="//div[contains(@class,'HomeSpecialistCardAtom_boxBlock')]//img[@alt]")
	public List<WebElement> spec_img;
	
	@FindBy(xpath="//div[contains(@class,'HomeSpecialistCardAtom_boxBlock')]//h5")
	public List<WebElement> spec_title;
	
	@FindBy(xpath="//div[contains(@class,'HomeSpecialistCardAtom_boxBlock')]//p")
	public List<WebElement> spec_desc;
	
	@FindBy(xpath="//div[contains(@class,'HomeSpecialistMolecule_specialistBlockArea__Head')]")
	public  List<WebElement> spec_IT;
	
	@FindBy(xpath="//div[contains(@class,'HomeSpecialistMolecule_specialistBlockArea__Head')]//p")
	public WebElement spec_IT_desc;
	
	@FindBy(xpath="//div[contains(@class,'HomeSpecialistCardAtom_boxBlock')]")
	public List<WebElement> Card_number;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public WebDriver driver;
	public home(WebDriver driver ) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	
	}
}
