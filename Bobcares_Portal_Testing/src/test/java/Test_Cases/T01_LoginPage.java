package Test_Cases;

import java.io.IOException;
import utilities.ExcelUtil;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Base_Class.BaseClass;
import Pages.HomePage;


public class T01_LoginPage extends BaseClass {
	HomePage homePage;
	@BeforeClass
	public void SetUp() throws IOException
	{
	//browserInitialization();
	homePage = new HomePage();
	
	}
  @Test
  public void Privacy_Error() throws Exception {
	  homePage.privacyError_Code();
  }
  @Test(dependsOnMethods ="Privacy_Error")
  public void InValid_logins() throws Exception 
  {
	  ExcelUtil.setExcelFile();
	  homePage.Valid_User_Login(ExcelUtil.getCellData(1, 1),ExcelUtil.getCellData(1, 0));
  }
  
  @Test(dependsOnMethods ="InValid_logins")
  public void Valid_logins() throws Exception 
  {
	  ExcelUtil.setExcelFile();
	  homePage.Valid_User_Login(ExcelUtil.getCellData(1, 0),ExcelUtil.getCellData(1, 1));
  }
  @Test(dependsOnMethods="Valid_logins")
  public void UserLogin_RedirectPage_Check() throws Exception 
  {
	 
	  
	  String Actul_Dashboard=homePage.UserLogin_RedirectPage();
	  String Expected_Dashboard="Dashboard";
	  Assert.assertEquals(Actul_Dashboard, Expected_Dashboard);
	  
  }
}
