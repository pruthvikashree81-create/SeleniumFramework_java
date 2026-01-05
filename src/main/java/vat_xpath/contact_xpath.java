package vat_xpath;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.WebElement;

public class contact_xpath {
	
	
@FindBy(xpath="//div[contains(@class,'ImageWithDescriptionMolecule')]//h1[contains(text(),'Let’s Talk')]")
	public WebElement banner_Title;
	
@FindBy(xpath="//div[contains(@class,'ImageWithDescriptionMolecule')]//p[contains(text(),'We’d love to hear from you. Whether you')]")	
	public WebElement banner_disc;

@FindBy(xpath="//div[contains(@class,'ContactFormMolecule_formBlockArea')]//h2[contains(text(),'Looking to hire or get hired? Let’s talk')]")
	public WebElement form_title;

@FindBy(xpath="//div[contains(@class,'ContactFormMolecule_formBlockArea')]//input[@id='full_name']")
	public WebElement full_name;

@FindBy(xpath="//div[contains(@class,'ContactFormMolecule_formBlockArea')]//input[@id='email']")
	public WebElement email;

@FindBy(xpath="//div[contains(@class,'ContactFormMolecule_formBlockArea')]//input[@id='phone']")
	public WebElement phone_numb;

@FindBy(xpath="//div[contains(@class,'ContactFormMolecule_formBlockArea')]//select[@id='subject']")
	public WebElement subject_dropdown;

@FindBy(xpath="//div[contains(@class,'ContactFormMolecule_formBlockArea')]//select[@id='subject']/option[@value='For Job Seekers']")
   public WebElement Subject_For_Job_Seekers;

@FindBy(xpath="//div[contains(@class,'ContactFormMolecule_formBlockArea')]//select[@id='subject']/option[@value='For Employers']")
    public WebElement subject_For_Employers;

@FindBy(xpath="//div[contains(@class,'ContactFormMolecule_formBlockArea')]//select[@id='subject']/option[@value='General Enquiries']")
	public WebElement Subject_General_Enquiries;
	
@FindBy(xpath="//div[contains(@class,'ContactFormMolecule_formBlockArea')]//textarea[@id='message']")	
	public WebElement message;

@FindBy(xpath="//div[contains(@class,'ContactFormMolecule_formBlockArea')]//input[@type='checkbox']")
     public WebElement mandatory_box;


@FindBy(xpath="//div[@class='recaptcha-checkbox-border']")
    public WebElement REcapta;


@FindBy(xpath="//div[contains(@class,'ContactFormMolecule_formBlockArea')]//button[@type='submit']")
     public WebElement submit_button;

	
@FindBy(xpath="//div[@class='ContactFormMolecule_formBlockArea__ZTRJK']")	
	public WebElement Thankyou_message;

@FindBy(xpath="//h2[@class='ThankYouMolecule_title__FK8r0']")
public WebElement text_message;

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public WebDriver driver;
	public contact_xpath(WebDriver driver ) {
		this.driver = driver;
		PageFactory.initElements(driver, this);


}
}