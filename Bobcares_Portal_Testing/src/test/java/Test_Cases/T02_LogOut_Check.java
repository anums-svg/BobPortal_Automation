package Test_Cases;

import java.io.IOException;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Base_Class.BaseClass;
import Pages.HomePage;
import utilities.ExcelUtil;

public class T02_LogOut_Check extends BaseClass {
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
  public void Logout() throws Exception 
  {
	  homePage.Logout_Check();
  }
	  	
}
