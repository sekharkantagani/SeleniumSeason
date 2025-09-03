package testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class mouseHoverPractice {

    WebDriver driver;

    @BeforeTest
    public void setUp() {
        // Set chromedriver path if needed
        // System.setProperty("webdriver.chrome.driver", "/path/to/chromedriver");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void mouseHoverPractice1() {
        driver.get("https://www.kvb.co.in/");

        WebElement menu = driver.findElement(By.xpath("(//a[@class='d-block'])[1]"));
        WebElement menu1 = driver.findElement(By.xpath("//a[@data-href='/personal/#loans']"));
        WebElement menu2 = driver.findElement(By.xpath("//a[@data-href=\"/personal/loans/vehicle-loans/\"]"));
        Actions action = new Actions(driver);
        action.moveToElement(menu).pause(2000).moveToElement(menu1).click(menu2).pause(5000).build().perform();

        // Wait 3 seconds - handle InterruptedException with try-catch
        

        // Example: click submenu after hover
//        WebElement submenu = driver.findElement(By.linkText("Internet Banking"));
//        submenu.click();
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
