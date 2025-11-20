package Test_Cases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Base_Class.BaseClass;
import Pages.HomePage;
import utilities.ExcelUtil;

public class T03_HomePage_Dropdown_Functions extends BaseClass {
	HomePage homePage;
	@BeforeClass
	public void SetUp() throws IOException
	{
		//browserInitialization();
		homePage = new HomePage();

	}
	@Test
	public void Login() throws Exception {
		homePage.privacyError_Code();
		ExcelUtil.setExcelFile();
		homePage.Valid_User_Login(ExcelUtil.getCellData(1, 0),ExcelUtil.getCellData(1, 1));
	}
	@Test(dependsOnMethods ="Login")
	public void Settings_page() throws Exception 
	{
		homePage.Settings_Check();
		String ExpectedSettingsPage=homePage.Settings_Check();
		String ActuslSettings="Edit Timezone";
		Assert.assertEquals(ExpectedSettingsPage, ActuslSettings);
	}
	@Test(dependsOnMethods ="Settings_page")
	public void Select_Time_Zone_check() throws Exception 
	{
		ExcelUtil.setExcelFile();
		homePage.Settings_Select_your_timezone(ExcelUtil.getCellData(1, 2));
		String ActualAlert=homePage.Settings_Select_your_timezone_Confirm();
		String ExpectedAlert="Success! Time zone has been updated successfully.";
		Assert.assertEquals(ActualAlert, ExpectedAlert);
	}
	@Test(dependsOnMethods="Select_Time_Zone_check")
	public void AccountDetailsPageConfirmationCheck() throws IOException
	{
		ExcelUtil.setExcelFile();
		String ActualConfirmation=homePage.AccountDetails_Confirmation(ExcelUtil.getCellData(1, 3), ExcelUtil.getCellData(1, 4), ExcelUtil.getCellData(1, 5), ExcelUtil.getCellData(1, 6), ExcelUtil.getCellData(1, 7), ExcelUtil.getCellData(1, 8), ExcelUtil.getCellData(1, 9), ExcelUtil.getCellData(1, 10),ExcelUtil.getCellData(1, 11),ExcelUtil.getCellData(1, 12));
		String ExpectedConfirmation="Success! Profile details has been updated.";
		Assert.assertEquals(ActualConfirmation, ExpectedConfirmation);
		
	}
	@Test(dependsOnMethods="AccountDetailsPageConfirmationCheck")
	public void AccountDetails_CancelButtonCheck()
	{
		String ActualFirstname=homePage.AccountDetails_CancelButton();
		String ExpectedFirstName=ExcelUtil.getCellData(1, 3);
		Assert.assertEquals(ActualFirstname, ExpectedFirstName);
	}
	@Test(dependsOnMethods="AccountDetails_CancelButtonCheck")
	public void ContactPage_AddContact_button() throws InterruptedException
	{
		homePage.ContactPage_AddContact(ExcelUtil.getCellData(2, 3), ExcelUtil.getCellData(2, 4), ExcelUtil.getCellData(2, 5), ExcelUtil.getCellData(2, 6), ExcelUtil.getCellData(2, 7), ExcelUtil.getCellData(2, 8), ExcelUtil.getCellData(2, 9), ExcelUtil.getCellData(2, 10),ExcelUtil.getCellData(2, 11),ExcelUtil.getCellData(2, 12), ExcelUtil.getCellData(2, 13), ExcelUtil.getCellData(2, 14));
	}
}

