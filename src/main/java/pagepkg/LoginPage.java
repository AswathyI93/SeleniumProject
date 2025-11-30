package pagepkg;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage 
{
	public WebDriver driver;
		
		//Locating email ID
		@FindBy(xpath="//*[@id=\"CustomerEmail\"]") 
		WebElement emailID;
			
		//Locating password
		@FindBy(xpath="//*[@id=\"CustomerPassword\"]")
		WebElement loginpswd;
		
		//Locating Login Btn
		@FindBy(xpath="//*[@id=\"customer_login\"]/button")
		WebElement LoginBtn;
		
		//Locating Account Btn
		@FindBy(xpath="//*[@href='/account']")
		WebElement AccountBtn;
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	public void SetValuesLogin(String email,String pass)
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
	    js.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');", emailID);
		emailID.sendKeys(email);
		
		js.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');", loginpswd);
		loginpswd.sendKeys(pass);
				
	}
	
	public void LoginClick() throws Exception
	{
		Actions actions = new Actions(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
	    js.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');", LoginBtn);
		actions.moveToElement(LoginBtn).click().perform();

		if(AccountBtn.isDisplayed())
		{
			System.out.println("Successfully Logged In.....!!!");
		}
		else
		{
			System.out.println("Login Failed..........!!!");
		}
		
	}
}
