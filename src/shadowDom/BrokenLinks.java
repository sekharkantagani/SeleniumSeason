package shadowDom;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class BrokenLinks {
	
	WebDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver= new ChromeDriver();
		driver.get("https://automationexercise.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
				
	}
	
	@Test
	public void brokenLinks1() throws IOException ,MalformedURLException{
		
// for shdow dom		//driver.findElement(By.xpath("//div[@id='shadow_host']")).getShadowRoot().findElement(By.cssSelector("input[type='text']")).sendKeys("selenium");
		
		List<WebElement> allLinks=driver.findElements(By.tagName("a"));
		
			for(WebElement link:allLinks) {
				
				String s=link.getAttribute("href");
				
//				URL url= new URL(s);
//				
//				HttpURLConnection http=(HttpURLConnection)url.openConnection();
//				http.setRequestMethod("HEAD");
//				http.connect();
//				int responseCode=http.getResponseCode();
//				
//				if(responseCode>=400) {
//					
//					System.out.println("broken link"+ link.getText()+"Status code is"+ responseCode);
//				}
//				else {
//					
//					System.out.println("Valid link"+ link.getText()+"Status code is"+ responseCode);
//				}
				try {
				    URL url = new URL(s);
				    HttpURLConnection http = (HttpURLConnection) url.openConnection();
				    http.setRequestMethod("HEAD");
				    http.connect();
				    int responseCode = http.getResponseCode();

				    if (responseCode >= 400) {
				        System.out.println("Broken link: " + s + " Status code: " + responseCode);
				    } else {
				        System.out.println("Valid link: " + s + " Status code: " + responseCode);
				    }
				} catch (Exception e) {
				    System.out.println("Error checking link: " + s + " - " + e.getMessage());
				}

				
				
			}

	}
	
	@AfterMethod
	public void teardown() throws InterruptedException
	{
		Thread.sleep(2000);
		driver.quit();
	}

}
		
		
		
	
