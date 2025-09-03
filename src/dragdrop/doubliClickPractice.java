package dragdrop;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class doubliClickPractice {
	
	WebDriver driver;
	
	
	@BeforeTest
	public void setUp(){
		
		driver= new ChromeDriver();
		
	}
	
	@Test
	
	public void dragDrop1() throws InterruptedException {
		
		driver.get("https://demoqa.com/buttons");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		Actions action=new Actions(driver);
		action.contextClick(driver.findElement(By.xpath("//button[@id='rightClickBtn']"))).perform();
		Thread.sleep(5000);
		action.doubleClick(driver.findElement(By.xpath("//button[@id='doubleClickBtn']"))).perform();
		Thread.sleep(5000);
		driver.navigate().to("https://chandanachaitanya.github.io/selenium-practice-site/?languages=Java&enterText=");
		
		Thread.sleep(5000);
		
		WebElement e= driver.findElement(By.id("programming-languages"));
		e.click();
		action.sendKeys(Keys.ARROW_DOWN).pause(2000)
		.sendKeys(Keys.ARROW_DOWN).pause(2000)
		.sendKeys(Keys.ARROW_UP).pause(2000)
		.sendKeys(Keys.ENTER).perform();
		 
		
	}
	
	@AfterTest
	public void tearDown() {
		driver.quit();
	}



}
