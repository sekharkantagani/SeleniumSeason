package shadowDom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ShadowDom {
	
	WebDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver= new ChromeDriver();
		driver.get("http://watir.com/examples/shadow_dom.html");
		driver.manage().window().maximize();
				
	}
	
	@Test
	public void shadowDom1() {
		
		driver.findElement(By.xpath("//div[@id='shadow_host']")).getShadowRoot().findElement(By.cssSelector("input[type='text']")).sendKeys("selenium");
		


	}
	
	@AfterMethod
	public void teardown() throws InterruptedException
	{
		Thread.sleep(2000);
		driver.quit();
	}

}
		
		
		
	
