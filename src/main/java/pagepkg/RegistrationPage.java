package pagepkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegistrationPage 
{
	public WebDriver driver;
	
	JavascriptExecutor js = (JavascriptExecutor) driver;
	
	//Locating FirstName
	@FindBy(xpath="//*[@id=\"RegisterForm-FirstName\"]")
	WebElement FirstName;
	
	//Locating LastName
	@FindBy(xpath="//*[@id=\"RegisterForm-LastName\"]")
	WebElement LastName;
	
	//Locating Phone number
	@FindBy(xpath="//*[@id=\"register_phone_number\"]")
	WebElement PhnNum;
	
	//Locating Email ID
	@FindBy(xpath="//*[@id=\"RegisterForm-email\"]")
	WebElement Email;
	
	//Locating Password
	@FindBy(xpath="//*[@id=\"RegisterForm-password\"]")
	WebElement Pswd;
	
	//Locating Register Now
	@FindBy(xpath="//*[@id=\"customer_login\"]/p[2]/a")
	WebElement registerNow;
		
	//Locating Register Button
	@FindBy(xpath="//*[@class='register-button']")
	WebElement RegisterBtn;
	
	//Locating Account Btn
	@FindBy(xpath="//*[@id=\"shopify-section-sections--16056432033885__header\"]/sticky-header/header/div/a[1]")
	WebElement AccntBtn;
		
	public RegistrationPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//Clicking on Login Button
	public void RegNowBtn() throws Exception
	{		
		JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');", registerNow);

	    
		registerNow.click();	
	}
	
	public void setValues(String FName,String LName,String PNum,String EmailID,String pass)
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
	    js.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');", FirstName);
		FirstName.sendKeys(FName);
		
		js.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');", LastName);
		LastName.sendKeys(LName);
		
		js.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');", PhnNum);
		PhnNum.sendKeys(PNum);
		
		js.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');", Email);
		Email.sendKeys(EmailID);
		
		js.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');", Pswd);
		Pswd.sendKeys(pass);
	}
	
	//Clicking on Register Button
	public void RegisterBtnClick() throws Exception
	{
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');", RegisterBtn);
		
		Actions actions = new Actions(driver);
		actions.moveToElement(RegisterBtn).click().perform();
		
	    js.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');", AccntBtn);
		actions.moveToElement(AccntBtn).click().perform();
		
		
		if(AccntBtn.isDisplayed())
		{
			System.out.println("Successful Registration........!!!");
		}
		else
		{
			System.out.println("Registration Failed........!!!");
		}
	}
}