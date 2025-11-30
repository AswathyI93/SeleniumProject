package pagepkg;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogOutPage 
{
	public WebDriver driver;
	
	//Locating Account Icon
	@FindBy(xpath="//*[@id=\"shopify-section-sections--16056432033885__header\"]/sticky-header/header/div/a[1]")
	WebElement AccountIcon;
	
	//Locating LogOut Btn
	@FindBy(xpath="//*[@id=\"shopify-section-template--16056434786397__main\"]/div/div/a")
	WebElement LogOutBtn;
	
	//Locating Account Btn
	@FindBy(xpath="//*[@id=\"shopify-section-sections--16056432033885__header\"]/sticky-header/header/div/a[1]")
	WebElement LoginBtn;
	
	public LogOutPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void LogOutClick() throws Exception
	{
		Actions actions = new Actions(driver);
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');", LogOutBtn);
	    
		actions.moveToElement(LogOutBtn).click().perform();
		
		js.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');", AccountIcon);
		actions.moveToElement(AccountIcon).click().perform();
	
		
		if (LoginBtn.isDisplayed()) 
		{
		    System.out.println("Logout successful!");
		} 
		else 
		{
		    System.out.println("Logout failed!");
		}
	}
}
