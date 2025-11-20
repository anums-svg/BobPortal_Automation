package Base_Class;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
public static ThreadLocal<RemoteWebDriver> driver = new ThreadLocal<RemoteWebDriver>();
@BeforeClass	
public void browserInitialization() {
WebDriverManager.chromedriver().setup();
setWebDriver(new ChromeDriver());
getWebDriver();
//getWebDriver().manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
getWebDriver().manage().window().maximize();
System.out.println("Browser Initiated 1");
String url = "https://catest-stage.poornam.com/";
getWebDriver().get(url);
System.out.println("Browser Initiated");
}

public void setWebDriver(RemoteWebDriver driverValue) {
driver.set(driverValue);
}

public RemoteWebDriver getWebDriver() {
return driver.get();
}
@AfterClass
public void closebrowser()
{
//getWebDriver().quit();
}
}
