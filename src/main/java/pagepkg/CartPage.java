package pagepkg;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage 
{
	public WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"cart-icon-bubble\"]")
	WebElement Cart;
	
	@FindBy(xpath="//*[@id=\"yt001-widget-reward\"]/div/div[4]/div[2]/div/div[1]/div[1]/div/div")
	WebElement CartClose;
	
	//Locating Account Btn
	@FindBy(xpath="//*[@id=\"shopify-section-sections--16056432033885__header\"]/sticky-header/header/div/a[1]")
	WebElement AccntBtn;
	
	
	public CartPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void CartOperations()
	{
			Actions actions = new Actions(driver);
			actions.moveToElement(Cart).click().perform();
			actions.moveToElement(CartClose).click().perform();
			
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');", AccntBtn);
			actions.moveToElement(AccntBtn).click().perform();		
	}	
	
}