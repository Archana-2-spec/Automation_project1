package basepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class Base_cls 
{
	public static WebDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.lakkadhaara.com/?srsltid=AfmBOooj7UNUjYVfC2xDvm9RXg_2vIEL2eZJ1NUI5EepVrr6Ned6k6yr");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	@AfterTest
	public void teardown() {
		driver.quit();
	}

}
