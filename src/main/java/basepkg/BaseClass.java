package basepkg;

import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import pagepkg.RegistrationPage;
import pagepkg.SS_FAQPage;
import pagepkg.CartPage;
import pagepkg.LogOutPage;
import pagepkg.LoginPage;
import pagepkg.ProductSearch;

public class BaseClass 
{

	public static WebDriver driver;
	
	public LoginPage Log;
	public RegistrationPage Reg;
	public ProductSearch Prod;
	public SS_FAQPage FAQ;
	public CartPage Cart;
	public LogOutPage LogOut;
	
	@BeforeTest
	public void SetUp()
	{
		driver=new ChromeDriver();
		driver.get("https://www.shumee.in/account/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
	}
	
	
	@BeforeMethod
	public void mthd(Method method)
	{		
		Log=new LoginPage(driver);
		Reg=new RegistrationPage(driver);
		Prod=new ProductSearch(driver);
		FAQ=new SS_FAQPage(driver);
		Cart=new CartPage(driver);
		LogOut=new LogOutPage(driver);
	}
	
	
	@AfterTest
	public void TearDown()
	{
		driver.quit();
	}	
}
