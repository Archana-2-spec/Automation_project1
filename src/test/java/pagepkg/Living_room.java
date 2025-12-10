package pagepkg;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Living_room 
{
	WebDriver driver;
	@FindBy(xpath = "//*[@id=\"HeaderMenu-living-room\"]/span") WebElement living;
	@FindBy(xpath = "//*[@id=\"HeaderMenu-living-room-coffee-table\"]") WebElement cofeetable;
	
	
	
	public Living_room(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	 public void login()
	  {
		 living.click();
		 cofeetable.click();
	  
		  
		  String expectedurl="https://www.lakkadhaara.com/collections/coffee-tables";
		  String actualurl=driver.getCurrentUrl();
		  
		  
		  if(actualurl.equals(expectedurl)) {
			  System.out.println("pass");
		  }
		  else {
			  System.out.println("fail");

		  }
		  
		 
			

	  }
}
