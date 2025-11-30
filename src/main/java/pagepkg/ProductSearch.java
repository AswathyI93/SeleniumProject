package pagepkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class ProductSearch
{
	public WebDriver driver;

	@FindBy(xpath="//*[@id=\"HeaderMenu-toys-by-age\"]/a/span")
	WebElement ToysByAge;
	
	@FindBy(xpath="//*[@id=\"HeaderMenu-toys-by-age-2-3-years\"]")
	WebElement AgeByCategory;
	
	@FindBy(xpath="/html/body/main/div[2]/div/div/aside/div/facet-filters-form[1]/form/div/div[2]/details[1]/div/fieldset/ul[1]/li[1]/label/svg[1]")
	WebElement AgeCategory;
	
	@FindBy(xpath="//*[@id=\"quinn-stories-1\"]/div/div[2]/div[2]/div/div[1]/div")
	WebElement WoodToyButterfly;
	
	@FindBy(xpath="/html/body/div[18]/div/div[1]/div/div[2]/div/div[1]/div/div[2]/div/div/div[2]/button[2]")
	WebElement AddToyToCart;
	
	@FindBy(xpath="//*[@id=\"ProductSubmitButton-template--16056433147997__main\"]")
	WebElement AddToBag;
	
	@FindBy(xpath="/html/body/div[18]/div/button")
	WebElement CloseWoodToyButterfly;
	
	
	@FindBy(xpath="//*[@id=\"HeaderMenu-bestsellers\"]")
	WebElement BestSeller;
	
	@FindBy(xpath="//*[@id=\"quick-add-template--16056435114077__product-grid6547379978333-submit\"]")
	WebElement Bag;
	
	
	public ProductSearch(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	public void MouseHover()
	{
		System.out.println("Mouse Hover starting......!!!!!");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		WebElement mouseHov=ToysByAge;
		
		if(ToysByAge.isDisplayed())
		{
			System.out.println("Toys By Age is available for Selection...!!!");
			
			Actions act=new Actions(driver);
			
			JavascriptExecutor js = (JavascriptExecutor) driver;
		    js.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');", ToysByAge);
			
			//Mouse Hover on element
			act.moveToElement(mouseHov).build().perform();
					
			js.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');", AgeByCategory);
			AgeByCategory.click();
		}
		else
		{
			System.out.println("Toys By Age is not available for Selection...!!!");
		}
	}


	
	public void ToySelection()
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');", WoodToyButterfly);
	    
		if(WoodToyButterfly.isDisplayed())
		{
			System.out.println("Wooden Butterfly Balance Toy is available.....!!!!");
			WoodToyButterfly.click();
			
			if(AddToyToCart.isDisplayed())
			{
				System.out.println("Add to cart button is available......!!!");
				
				js.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');", AddToyToCart);
				AddToyToCart.click();
				
				if(CloseWoodToyButterfly.isDisplayed())
				{
					System.out.println("Close button is available......!!!!");
					
					js.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');", CloseWoodToyButterfly);
					CloseWoodToyButterfly.click();
				}
				else
				{
					System.out.println("Close button is not available......!!!!");
				}
			}
			else
			{
				System.out.println("Add to cart button is not available......!!!");
			}	
		}
		else
		{
			System.out.println("Wooden Butterfly Balance Toy is available.....!!!!");
		}
	}	
	
	public void BestSeller()
	{
		if(BestSeller.isDisplayed())
		{
			System.out.println("Best Seller is available..........!!!");
			
			JavascriptExecutor js = (JavascriptExecutor) driver;
		    js.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');", BestSeller);
		    
		    Actions actions = new Actions(driver);
			actions.moveToElement(BestSeller).click().perform();
			
			js.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');", Bag);
			actions.moveToElement(Bag).click().perform();
	
			
		}
	}
}