package frameHandles;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FrameHandles {
	
	
	WebDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		
	}
	
	@Test
	public void FrameHandles1() throws InterruptedException{
		driver.get("https://jqueryui.com/droppable/");
		Thread.sleep(3000);
		
		Actions action= new Actions(driver);
		
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='demo-frame']")));
		action.dragAndDrop(
                driver.findElement(By.xpath("//p[text()='Drag me to my target']")),
                driver.findElement(By.xpath("//p[text()='Drop here']"))
            ).pause(200).perform();
		
		driver.switchTo().defaultContent();
		driver.findElement(By.xpath("//a[text()='Button']")).click();
		Thread.sleep(3000);
		
		

        Thread.sleep(5000);
		
		
	}
	
	@AfterTest
	public void TearDown() {
		driver.quit();
		
	}

}
