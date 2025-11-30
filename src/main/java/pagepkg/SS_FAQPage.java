package pagepkg;

import java.io.File;
//import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SS_FAQPage 
{
	WebDriver driver;
	
	@FindBy(xpath="//*[@href='/pages/faqs']")
	WebElement FAQ;
	
	
	public SS_FAQPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void FAQClick() throws Exception 
	{
		if(FAQ.isDisplayed())
		{
			System.out.println("FAQ Link is available....!!!");
			
			JavascriptExecutor js = (JavascriptExecutor) driver;
		    js.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');", FAQ);
			
			Actions Act=new Actions(driver);
			Act.moveToElement(FAQ).click().perform();
		}
		else
		{
			System.out.println("FAQ Link is not available....!!!");
		}
		
	}
	
	public void screenshot() throws Exception
	{
		System.out.println("Taking Screenshots....!!!");
		
		//Get the body element
		WebElement body=driver.findElement(By.tagName("body"));
				
		Actions Act=new Actions(driver);
		
		//Take screenshot and page down multiple times
		for(int i=0;i<4;i++)
		{
			//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
			File scr=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			Thread.sleep(3000);
			FileHandler.copy(scr, new File("E://ScreenShot//FAQ_"+i+".png"));
			
			System.out.println("Screenshot : "+(i+1)+" taken...!!!");
			Act.sendKeys(Keys.PAGE_DOWN).perform();
			
		}
	}	
}