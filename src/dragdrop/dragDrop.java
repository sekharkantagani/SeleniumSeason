package dragdrop;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class dragDrop {
	
	WebDriver driver;
	
	
	@BeforeTest
	public void setUp(){
		
		driver= new ChromeDriver();
		
	}
	
	@Test
	
	public void dragDrop1() throws InterruptedException {
		
		driver.get("https://jqueryui.com/droppable/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='demo-frame']")));		
		Actions action= new Actions(driver);
		
		
		action.dragAndDrop(
                driver.findElement(By.xpath("//p[text()='Drag me to my target']")),
                driver.findElement(By.xpath("//p[text()='Drop here']"))
            ).pause(200).perform();

        Thread.sleep(2000);
	}
	
	@AfterTest
	public void tearDown() {
		driver.quit();
	}



}
