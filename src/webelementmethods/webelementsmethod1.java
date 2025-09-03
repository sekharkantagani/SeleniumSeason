package webelementmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class webelementsmethod1 {

	private static final By By = null;

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();

		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();

//		WebElement usernameText = driver.findElement(By.id("username"));

		// usernameText.sendKeys("reyaz0806");
		driver.findElement(By.id("username")).sendKeys("reyaz0806");
		Thread.sleep(3000);
		driver.close();

	}

}
