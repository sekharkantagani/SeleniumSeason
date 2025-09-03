package windowHandlesPackage;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class WindowHandlePractice {
	
	
	
	WebDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver= new ChromeDriver();
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
	
	}
	
	@Test
	public void mainPractice() throws InterruptedException {
		
		String homeWindowId=driver.getWindowHandle();
		System.out.println(homeWindowId);
		driver.findElement(By.xpath("//img[@src='img/google-play.png']")).click();
		
		//switchToWindow("Not Found");
		Set<String> homeWindowIds= driver.getWindowHandles();
		
		Iterator<String> it=homeWindowIds.iterator();
		
		while(it.hasNext()) {
			
			driver.switchTo().window(it.next());
			
			if(driver.getTitle().equals("Not Found")) {
				break;
			}
			
			
		}
		
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Selenium");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		Thread.sleep(3000);
		
		driver.switchTo().window(homeWindowId);
		
		Thread.sleep(3000);

		driver.findElement(By.xpath("//img[contains(@src,'ios')]")).click();
		
		Thread.sleep(3000);
		homeWindowIds= driver.getWindowHandles();
		
		it=homeWindowIds.iterator();
		
		
		while(it.hasNext()) {
			driver.switchTo().window(it.next());
			if(driver.getTitle().equals("TestFlight - Apple")) {
				
				break;
			}
			
			
		}
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[text()='Terms of Service']")).click();
		
		Thread.sleep(2000);
		
		driver.switchTo().window(homeWindowId);
		
		Thread.sleep(3000);
		homeWindowIds= driver.getWindowHandles();
		
		it=homeWindowIds.iterator();
		
		while(it.hasNext()) {
			
			driver.switchTo().window(it.next());
			if(driver.getTitle().equals("Legal - TestFlight & Privacy  - Apple")) {
				break;
			}
		}
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[@class='banner-content__cta typography-tout more']")).click();
		
		Thread.sleep(3000);
		
		driver.switchTo().window(homeWindowId);
		
		Thread.sleep(10000);
		
		
		
		
		
		
		
		
	}

//	private void switchToWindow(String string) {
//		// TODO Auto-generated method stub
//		
//	}

	
	@AfterTest
	public void tearDown() {
		driver.quit();
	}
}
