package tabledata;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DynamicTableData {
	
	WebDriver driver;
	
	@BeforeTest
	public void setUP() {
		
		driver = new ChromeDriver();
		driver.get("https://www.timeanddate.com/worldclock/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void TableData1() {
		
//	WebElement table=	driver.findElement(By.xpath("//table[@class='zebra fw tb-theme']/tbody"));
//	
//	List<WebElement> t=table.findElements((By.tagName("tr")));
		
		List<WebElement> t = driver.findElements(By.xpath("//table[@class='zebra fw tb-theme']/tbody/tr"));

	
	for(WebElement e:t) {
		
		System.out.println(e.getText()+"\t");
	}
		
		
		
	}
	
	@AfterTest
	public void tear() {
		
		driver.quit();
		
	}

}
