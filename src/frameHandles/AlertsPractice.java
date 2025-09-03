package frameHandles;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.Assert;

public class AlertsPractice {
	
	
	WebDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		
	}
	
	@Test
	public void FrameHandles1() throws InterruptedException{
		driver.get("https://demo.guru99.com/V4/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("mngr589366");
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("yjahunA");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@name='btnLogin']")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[text()='Delete Customer']")).click();
		
		driver.findElement(By.xpath("//input[@name='cusid']")).sendKeys("123");

		
		driver.findElement(By.xpath("//input[@name='AccSubmit']")).click();
		
		System.out.println(driver.switchTo().alert().getText());
		
		driver.switchTo().alert().dismiss();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@name='AccSubmit']")).click();
		String alertText1= driver.switchTo().alert().getText();
		
		Assert.assertEquals(alertText1, "Do you really want to delete this Customer?");
		
		
		
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
		
		System.out.println(driver.switchTo().alert().getText());
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
		
		
		
		
		
		
		
//		Alert al=driver.switchTo().alert();
//		
//		al.
		
	}
	
	@AfterTest
	public void TearDown() {
		driver.quit();
		
	}

}
