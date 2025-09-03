package dragdrop;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class dragDrop2 {
	
	WebDriver driver;
	
	
	@BeforeTest
	public void setUp(){
		
		driver= new ChromeDriver();
		
	}
	
	@Test
	
	public void dragDrop1() throws InterruptedException {
		
		driver.get("https://emicalculator.net/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		WebElement e= driver.findElement(By.cssSelector("span.ui-slider-handle.ui-corner-all.ui-state-default"));
		
		Actions action=new Actions(driver);
		
		action.dragAndDropBy(e, 164, 0).perform();
		Thread.sleep(5000);
		
		System.out.println(action.dragAndDropBy(e, 164, 0));
		
	}
	
	@AfterTest
	public void tearDown() {
		driver.quit();
	}



}
