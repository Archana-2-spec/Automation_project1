package pagepkg;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_page 
{
	WebDriver driver;
	@FindBy(xpath = "//*[@id=\"shopify-section-sections--14526214570064__header\"]/sticky-header/header/div/a[1]") WebElement log;
	@FindBy(xpath = "//*[@id=\"CustomerEmail\"]") WebElement email;
	@FindBy(xpath = "//*[@id=\"CustomerPassword\"]") WebElement pass;
	
	
	public Login_page(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void display(String emails,String password) {
		email.sendKeys(emails);
	    pass.sendKeys(password);
	}
	public void login() {
		log.click();
	}

}
