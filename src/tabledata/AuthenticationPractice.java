package tabledata;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AuthenticationPractice {
	
	
	WebDriver driver;
	
	@BeforeTest
	public void setUp() throws InterruptedException {
		
		driver= new ChromeDriver();
		
		driver.get("http://the-internet.herokuapp.com/basic_auth");
		
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		
	}
	
	@Test
	public void authenticationPractice1() throws AWTException, InterruptedException {
		
		String username="admin";
		
		StringSelection SS= new StringSelection(username);
		
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(SS, null);
		
		Robot r= new Robot();
		
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_CONTROL);
		
		r.delay(2000);
		
		r.keyPress(KeyEvent.VK_TAB);
		r.keyRelease(KeyEvent.VK_TAB);
		
		r.delay(2000);
		String password="admin";
		
		SS= new StringSelection(password);
		
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(SS, null);
		
		
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_CONTROL);
		
		r.delay(2000);
		
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
		Thread.sleep(2000);
		
		Assert.assertEquals(driver.findElement(By.xpath("//h3/following-sibling::p")).getText().trim(),"Congratulations! You must have the proper credentials." );
	}
	
	
	
	@AfterMethod
	public void end() {
		driver.quit();
	}

}
