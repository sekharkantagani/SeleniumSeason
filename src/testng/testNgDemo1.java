package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class testNgDemo1 {

	WebDriver driver;

	@BeforeTest
	public void setup() {
		// Set the driver path if required
		// System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");
		driver = new ChromeDriver();
	}

	@Test
	public void execution() throws InterruptedException {
		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
	}

	@Test(dependsOnMethods = "execution")
	public void verifyLoginPageText() {
		WebElement e = driver.findElement(
				By.xpath("/html[1]/body[1]/table[2]/tbody[1]/tr[1]/td[2]/form[1]/table[1]/tbody[1]/tr[1]/td[1]"));
		String d = e.getText();
		System.out.println("Page Text: " + d);
	}

	@Test(enabled = true)
	public void login() {

		WebElement e1 = driver.findElement(By.xpath("//input[@id='username']"));
		e1.click();
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			e.printStackTrace(); // This prints the exception details to console
		}
	}

	@AfterClass
	public void close() {
		driver.quit();
	}
}
