package vat_xpath;

import org.openqa.selenium.WebDriver;


import java.util.List;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class about_xpath {
	
	
@FindBy(xpath="//div[contains(@class,'ImageWithDescriptionMolecule_innerBannerAreaTop')]//h1")	
public WebElement banner_title;

@FindBy(xpath="//p[contains(text(),'Learn how we deliver transparent, reliable staffin')]")
public WebElement banner_desc_Learn_how ;

@FindBy(xpath="//p[contains(text(),'VAT Talent is a specialist recruitment agency focu')]")
public WebElement banner_desc_VAT_Talent;




@FindBy(xpath="//div[contains(@class,'WeSpecialiseMolecule_description')]//p")
public WebElement WeSpecialiseMolecule_description;

@FindBy(xpath="//div[contains(@class,'SpecialiseCarouselAtom_specilaliseCarouselBlockArea')]//h2")
public WebElement  WeSpecialiseMolecule_desc_right;

@FindBy(xpath="//button[contains(@class,'prevButton')]//*[name()='path' and contains(@d,'m18 15-6-6')]")
public WebElement  WeSpecialiseMolecule_card_frontarrow;

@FindBy(xpath="//button[contains(@class,'SpecialiseCarouselAtom_nextButton')]//*[name()='path']")
public WebElement 	WeSpecialiseMolecule_card_backtarrow;
	
@FindBy(xpath="//div[contains(@class,'OurStoryMolecule_ourStoryArea')]")
public WebElement our_story_all;

@FindBy(xpath="//h2[normalize-space()='Our Mission']")
public WebElement Our_mission;

@FindBy(xpath="//p[contains(text(),'To deliver responsive, transparent, and high-quali')]")
public WebElement Our_mission_desc;

@FindBy(xpath="//h2[normalize-space()='What Drives Us']")
public WebElement What_Drives_Us;

@FindBy(xpath="//div[contains(@class,'MissionCardAtom_card')]//h5")
public List<WebElement> card_title;

@FindBy(xpath="//div[contains(@class,'MissionCardAtom_card')]//p")
public List<WebElement> card_desc;

@FindBy(xpath="//div[contains(@class,'MeetOurTeamMolecule_meetarea')]//h2")
public WebElement meet_our_team_title;

@FindBy(xpath="//div[contains(@class,'MeetOurTeamMolecule_meetarea')]//p")
public List<WebElement> meet_our_team_desc;

	
@FindBy(xpath="//div[contains(@class,'MeetOurTeamMolecule_meetarea')]//div[@class='MeetOurTeamMolecule_meetareaLeft__bl2QJ']//a[@class='VATButtonAtom_button__SMTcS']")	
public WebElement  meet_our_team_button;

@FindBy(xpath="//section[contains(@class,'WorkWithUsMolecule_workWithUs')]")
public WebElement work_with_us_all;

@FindBy(xpath="//div[contains(@class,'MissionCardAtom_iconWrapper')]")
public WebElement cards_icons;



	
//div[contains(@class,'MissionCardAtom_card')]//h5[text()="Trust"]//..//div[contains(@class,'MissionCardAtom_iconWrapper')]	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	
	
	
	
	public WebDriver driver;
	public about_xpath(WebDriver driver ) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

}
}