package webelementmethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class browserLaunch {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		// WebDriver driver=new Chromedriver();
		WebDriver driver = new ChromeDriver();

		Thread.sleep(3000);

		driver.manage().window().maximize();

		Thread.sleep(3000);

		driver.get("https://www.facebook.com/");

		System.out.println(driver.getTitle());

		System.out.println(driver.getCurrentUrl());

		//System.out.println(driver.getPageSource());

//		System.out.println(driver.getWindowHandle());
//
//		System.out.println(driver.getWindowHandles());
		// driver.close();
		driver.quit();

	}

}
