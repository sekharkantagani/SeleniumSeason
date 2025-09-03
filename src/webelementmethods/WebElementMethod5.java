package webelementmethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementMethod5 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.get("https://adactinhotelapp.com/");
		driver.manage().window().maximize();

		driver.findElement(By.name("login")).submit();
		Thread.sleep(3000);
		System.out.println(driver.findElement(By.id("username_span")).isDisplayed());

		driver.quit();

	}

}
