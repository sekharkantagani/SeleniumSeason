package tabledata;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class tableData {
	
	WebDriver driver;
	
	@BeforeTest
	public void setUP() {
		
		driver = new ChromeDriver();
		driver.get("https://www.timeanddate.com/worldclock/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void TableData1() {
		
	//System.out.println(	driver.findElement(By.xpath("/html/body/div[@class='main-content-div']/section/div/section/div/div/table/tbody/tr")).getText());
	
		driver.findElement(By.xpath("/html/body/div[@class='main-content-div']/section/div/section/div/div/table/tbody/tr"));
		
		for(int i=1; i<=36; i++) {
			
			System.out.println(driver.findElement(By.xpath("/html/body/div[@class='main-content-div']/section/div/section/div/div/table/tbody/tr["+i+"]")).getText());
		}
		
		
	}
	
	@AfterTest
	public void tear() {
		
		driver.quit();
		
	}

}
