package frameHandles;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

@Test
public class ScreenShotPractice {
	
	WebDriver driver;
	
	
	@BeforeTest
	public void setUp() {
		
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://adactinhotelapp.com/");
		
		
	}
	@Test
	public void screenShotPractice1() throws IOException {
		
	TakesScreenshot ts =(TakesScreenshot)driver;
	File src=ts.getScreenshotAs(OutputType.FILE);
	
	FileUtils.copyFile(src, new File("C:\\FLM5th DEC\\homepage.png"));
	
	
	
	}
	
	@AfterTest
	public void tearDown() {
		
		driver.quit();
	}

}
