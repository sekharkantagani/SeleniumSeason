package tabledata;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FilesUpload {
	
	WebDriver driver;
	
	@BeforeTest
	public void setUP() {
		
		 driver=	new ChromeDriver();
		  driver.get("https://imgur.com/");
		  driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	
	@Test
	public void TableData1() throws InterruptedException, AWTException {
		
		
		driver.findElement(By.xpath("//img[@alt='New post']")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//label[text()='Choose Photo/Video']")).click();
		
		Thread.sleep(2000);
		
		String path="C:\\FLM5th DEC\\homepage.PNG";
		StringSelection stringSelection=new StringSelection(path);
		//Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);
		
		Thread.sleep(3000);
		
		Robot r= new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_CONTROL);
		
		
		Thread.sleep(3000);
		//Enter 
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
		Thread.sleep(5000);
		
		
		
	}
	
	@AfterTest
	public void tear() {
		
		driver.quit();
		
	}

}
