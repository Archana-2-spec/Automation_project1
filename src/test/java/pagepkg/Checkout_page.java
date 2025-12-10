package pagepkg;

import java.io.File;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Checkout_page 
{
	WebDriver driver;
	@FindBy(xpath = "//*[@id=\"quick-add-template--14526214045776__product-grid6919946797136-submit\"]") WebElement add;
	@FindBy(xpath = "//*[@id=\"cart-notification-form\"]/button") WebElement checkout;
	
	

	
	public Checkout_page(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void method()  {
		add.click();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		WebElement ele=wait.until(ExpectedConditions.elementToBeClickable(checkout));
		ele.click();
		
		WebElement rightclick=driver.findElement(By.xpath("//*[@id=\"email\"]"));
		Actions act=new Actions(driver);
		act.contextClick(rightclick);
		act.perform();	
		System.out.println("successfull");
		
		WebElement firstname=driver.findElement(By.xpath("//input[@name=\"firstName\"]"));
		firstname.sendKeys("abc");
		
		act.keyDown(firstname,Keys.CONTROL).sendKeys("a");
		act.keyUp(Keys.CONTROL);                                 
		act.keyDown(firstname,Keys.CONTROL).sendKeys("c");
		act.keyUp(Keys.CONTROL);
		
		
		WebElement lastname=driver.findElement(By.xpath("//input[@name=\"company\"]"));
		act.keyDown(lastname,Keys.CONTROL).sendKeys("v");
		act.keyUp(Keys.CONTROL);
		act.perform();
		
		WebElement dropdown=driver.findElement(By.xpath("//select[@name=\"zone\"]"));
		Select se2=new Select(dropdown);
		se2.selectByValue("AN");
		dropdown.click();
		
		
		
	}
	public void methd() throws Exception {
		File s= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s, new File("C:\\Users\\lenovo\\Desktop\\selenium works\\screenshot\\Screen.png"));
		
	}
	
	
	

}
