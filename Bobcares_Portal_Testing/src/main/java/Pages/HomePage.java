package Pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import Base_Class.BaseClass;

public class HomePage extends BaseClass{

		public HomePage() {
		PageFactory.initElements(getWebDriver(), this);  // Constructor
}
		@FindBy(xpath="//button[@id='details-button']")
		public WebElement Advanced;
		@FindBy(xpath="//a[@class='small-link']")
		public WebElement Procced_Link;
		@FindBy (xpath="//span[contains(text(),\"Bobcares Portal\")]")
		public WebElement Bob_portal_LoginPage; 
		@FindBy(xpath="//input[@type='email']")
		public WebElement UserName;
		@FindBy(xpath="//input[@type='password']")
		public WebElement Passwd;
		@FindBy(xpath="//button[@type='submit']")
		public WebElement SubmitButton;
		@FindBy(xpath="//img[@class='navbar-brand-img slash-brand-image']")
		public WebElement Portal_Home_Logo;
		@FindBy(xpath="//h6[contains(text(),'Dashboard')]")
		public WebElement Portal_Dashboard_Page;
		@FindBy(xpath="//i[@class='fas fa-solid fa-caret-down mx-2 text-secondary']")
		public WebElement Homepage_Dropdown;
		@FindBy(xpath="(//span[contains(text(),'Logout')])[2]")
		public WebElement Logout_Button;
		@FindBy(xpath="(//span[contains(text(),'Settings')])[2]")
		public WebElement Settings_Button;
		@FindBy(xpath="//h3[contains(text(),'Edit Timezone')]")
		public WebElement SettingsPage;
		@FindBy(xpath="//select[@id='timezone']")
		public WebElement TimeZoneDropdown;
		@FindBy(xpath="//li[@id=\"select2-timezone-result-oa32-Europe/Oslo\"]")
		public WebElement TimeZoneDropdown_Value;
		@FindBy (xpath="//button[@class='btn btn-success mt-4']")
		public WebElement TimeZone_SaveButton;
		@FindBy(xpath="//span[contains(text(),' Time zone has been updated successfully.')]")
		public WebElement TimeZone_SaveConfirmation;
		@FindBy(xpath="(//span[contains(text(),'Account Details')])[2]")
		public WebElement Account_Details_Button;
		@FindBy(xpath="//input[@name='firstname']")
		public WebElement AccountDetails_firstname;
		@FindBy(xpath="//input[@name='lastname']")
		public WebElement AccountDetails_lastname;
		@FindBy(xpath="//input[@name='address1']")
		public WebElement AccountDetails_address1;
		@FindBy(xpath="//input[@name='address2']")
		public WebElement AccoountDetails_address2;
		@FindBy(xpath="//input[@name=\"companyname\"]")
		public WebElement AccountDetails_companyname;
		@FindBy(xpath="//select[@id='country']")
		public WebElement countryDropdown;
		@FindBy(xpath="//input[@name=\"city\"]")
		public WebElement AccountDetails_city;
		@FindBy(xpath="//input[@name=\"state\"]")
		public WebElement AcountDetails_state;
		@FindBy(xpath="//input[@name=\"postcode\"]")
		public WebElement AccountDetails_postcode;
		@FindBy(xpath="//input[@name=\"phonenumber\"]")
		public WebElement Accountdetails_phonenumber;
		@FindBy(xpath="//button[@type=\"submit\"]")
		public WebElement AccountDetails_SubmitButton;
		@FindBy(xpath="//a[contains(text(),'Cancel')]")
		public WebElement AccountDetails_CancelButton;
		@FindBy(xpath=" //span[contains(text(),' Profile details has been updated.')]")
		public WebElement AccountDetails_Confirmation;
		@FindBy(xpath="//div[@class=\"form-group-focused\"]")
		public WebElement AccountDetails_validation;
		@FindBy(xpath="(//span[contains(text(),'Contacts')])[2]")	
		public WebElement Contacts_Button;
		@FindBy(xpath="//a[contains(text(),' Add Contact')]")
		public WebElement Contacts_AddBUtton;
		@FindBy(xpath="//input[@id=\"first-name\"]")
		public WebElement Contact_firstname;
		@FindBy(xpath="//input[@id=\"address-1\"]")
		public WebElement Contact_address1;
		@FindBy(xpath="//input[@id=\"address-2\"]")
		public WebElement Contact_address2;
		@FindBy(xpath="//input[@id=\"last-name\"]")
		public WebElement Contact_last_name;
		@FindBy(xpath="//input[@id='company-name']")
		public WebElement Contact_companyname;
		@FindBy(xpath="//input[@id='contact-email']")
		public WebElement Contact_email;
		@FindBy(xpath="//input[@id='city-dd']")
		public WebElement Contact_city;
		@FindBy(xpath="//input[@id='state-dd-input']")
		public WebElement Contact_state;
		@FindBy(xpath="//input[@id='postcode']")
		public WebElement Conatct_postcode;
		@FindBy(xpath="//input[@id='contact-phonenumber']")
		public WebElement Conatct_phoneNumber;
		@FindBy(xpath="//select[@id='country-dd']")
		public WebElement Contact_countryDropdown;
		@FindBy(xpath="//button[@type='submit']")
		public WebElement Contact_SubmitButton;
		@FindBy(xpath="(//span[contains(text(),'User Management')])[2]")
		public WebElement User_Management_Button;
	
		
		
		
		
		public void privacyError_Code() throws Exception
		{
			Thread.sleep(2000);
			Advanced.click();
			Thread.sleep(2000);
			Procced_Link.click();			
		}
		public void Valid_User_Login(String Email, String Password) throws Exception
		{
			UserName.clear();
			UserName.sendKeys(Email);
			Thread.sleep(500);
			Passwd.clear();
			Passwd.sendKeys(Password);
			SubmitButton.click();
		}
		
		public String UserLogin_RedirectPage()
		{
			String Dashobard_Page=Portal_Dashboard_Page.getText();
			System.out.println(Dashobard_Page);
			return Dashobard_Page;
		}
		
		public void Logout_Check()
		{
			Homepage_Dropdown.click();
			Logout_Button.click();
		}
		
		public String Settings_Check()
		{
			Homepage_Dropdown.click();
			Settings_Button.click();
			String ExpectedSettingsPage=SettingsPage.getText();
			return ExpectedSettingsPage;
		}
		public void  Settings_Select_your_timezone(String TimeZone)
		{
			Select select = new Select(TimeZoneDropdown); 
	        select.selectByVisibleText(TimeZone);
	        TimeZone_SaveButton.click();
		}
		
		public String Settings_Select_your_timezone_Confirm()
		{
	        String ExpectedSaveAlert=TimeZone_SaveConfirmation.getText();
	        System.out.println(ExpectedSaveAlert);
	        return ExpectedSaveAlert;
		}
		
		public String AccountDetails_Confirmation(String firstName, String lastname, String address1, String address2, String companyname, String country, String city, String state, String postcode, String phonenumber)
		{
			Homepage_Dropdown.click();
			Account_Details_Button.click();
			AccountDetails_firstname.clear();
			AccountDetails_firstname.sendKeys(firstName);
			AccountDetails_lastname.clear();
			AccountDetails_lastname.sendKeys(lastname);
			AccountDetails_address1.clear();
			AccountDetails_address1.sendKeys(address1);
			AccoountDetails_address2.clear();
			AccoountDetails_address2.sendKeys(address2);
			AccountDetails_companyname.clear();
			AccountDetails_companyname.sendKeys(companyname);
			Select select = new Select(countryDropdown); 
	       select.selectByVisibleText(country);
			AccountDetails_city.clear();
			AccountDetails_city.sendKeys(city);
			AcountDetails_state.clear();
			AcountDetails_state.sendKeys(state);
			AccountDetails_postcode.clear();
			AccountDetails_postcode.sendKeys(postcode);
			Accountdetails_phonenumber.clear();
			Accountdetails_phonenumber.sendKeys(phonenumber);
			AccountDetails_SubmitButton.click();
			String ExpectedConfirmation=AccountDetails_Confirmation.getText();
			return ExpectedConfirmation;			
		}
		
		public String AccountDetails_CancelButton()
		{
			AccountDetails_firstname.sendKeys("1");
			AccountDetails_CancelButton.click();
			Homepage_Dropdown.click();
			Account_Details_Button.click();
			String ActualFirstname=AccountDetails_firstname.getAttribute("value");		
			return ActualFirstname;						
		}
		
		public void ContactPage_AddContact(String C_firstName, String C_lastname, String C_address1, String C_address2, String C_companyname, String C_invalidEmail, String C_country, String C_city, String C_state, String C_postcode, String C_phonenumber, String C_Email) throws InterruptedException
		{
			Homepage_Dropdown.click();
			Contacts_Button.click();
			Contacts_AddBUtton.click();
			Contact_firstname.sendKeys(C_firstName);
			Contact_last_name.sendKeys(C_lastname);
			Contact_address1.sendKeys(C_address1);
			Contact_address2.sendKeys(C_address2);
			Contact_companyname.sendKeys(C_companyname);
			Thread.sleep(1000);
			Contact_email.sendKeys(C_invalidEmail);
		    Select select = new Select(Contact_countryDropdown); 
		    select.selectByVisibleText(C_country);
		    Contact_state.sendKeys(C_state);
			Contact_city.sendKeys(C_city);			
			Conatct_postcode.sendKeys(C_postcode);
			Conatct_phoneNumber.sendKeys(C_phonenumber);
			Contact_SubmitButton.click(); // email validation
			Contact_email.sendKeys(C_Email);
			Contact_SubmitButton.click();
						
		}
			
}
