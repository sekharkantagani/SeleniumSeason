package frameHandles;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class CheckBoxes {
	
	WebDriver driver;
	
	@BeforeTest
	
	public void setUp() {
		
		driver= new ChromeDriver();
		driver.get("https://chandanachaitanya.github.io/selenium-practice-site/?languages=Java&enterText=");
		driver.manage().window().maximize();
		
		
	}
	
	@Test
	public void CheckBoxesPractice() throws InterruptedException {
		
	//	driver.findElement(By.xpath("//input[@id='bicycle-checkbox']")).click();
		//Thread.sleep(3000);
		
//		List<WebElement> all=driver.findElements(By.xpath("//input[@type='checkbox']"));
//		
//		for(WebElement c:all) {
//			if(c.getText()=="bike-checkbox") {
//				break;
//			}
//			if(!c.isSelected()) {
//				
//				c.click();
//				
//			}
//		}
//			
		
		Assert.assertFalse(driver.findElement(By.xpath("//input[@id='bicycle-checkbox']")).isSelected());
		
		Assert.assertFalse(driver.findElement(By.xpath("//input[@id='tricycle-checkbox']")).isSelected());
		Assert.assertFalse(driver.findElement(By.xpath("//input[@id='bike-checkbox']")).isSelected());
		
		
		
	}
	
	@AfterTest
	
	public void tearDown() {
		
		driver.quit();
		
	}
	
	
	

}
