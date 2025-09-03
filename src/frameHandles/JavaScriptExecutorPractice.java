package frameHandles;

import java.awt.Window;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class JavaScriptExecutorPractice {
	
	WebDriver driver;
	
	@BeforeTest
	 public void setUp() {
		
		driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void javaScriptExecutorPractice1() throws InterruptedException {
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    
	    // Set username and password using JS (new locators)
//	    driver.findElement(By.name("username")).sendKeys("Admin");
//	    driver.findElement(By.name("password")).sendKeys("admin123");
//	    driver.findElement(By.xpath("//button[@type='submit']")).click();
	    
//	    js.executeScript("document.querySelector(\"input[placeholder='Username']\").value='Admin';");
//	    js.executeScript("document.querySelector(\"input[placeholder='Password']\").value='admin123';");
//	    js.executeScript("document.querySelector('button[type=submit]').click();");
	    Thread.sleep(3000);
//	    
//	    WebElement element = driver.findElement(By.id("target-element"));
//	    JavascriptExecutor js = (JavascriptExecutor) driver;
//	    js.executeScript("arguments[0].scrollIntoView(true);", element);
//	    
//	    WebElement button = driver.findElement(By.id("submit-button"));
//	    JavascriptExecutor js = (JavascriptExecutor) driver;
//	    js.executeScript("arguments[0].click();", button);
//	    
//	    WebElement input = driver.findElement(By.name("username"));
//	    JavascriptExecutor js = (JavascriptExecutor) driver;
//	    js.executeScript("arguments[0].value='admin';", input);
//	    
//	    JavascriptExecutor js = (JavascriptExecutor) driver;
//	    js.executeScript("window.scrollBy(0, 500);"); // Scroll down 500px
//
//	    JavascriptExecutor js = (JavascriptExecutor) driver;
//	    String title = (String) js.executeScript("return document.title;");
//	    System.out.println("Page title: " + title);



	}
	
	@AfterTest
	public void tearDown() {
		driver.quit();
	}

}
