package testCases;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCase1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.cssSelector("[href='http://www.facebook.com/nopCommerce']")).click();
		String mainWindow = driver.getWindowHandle();
		Set<String> windowIDs = driver.getWindowHandles();
		for (String windowid : windowIDs) {
			if (!windowid.equals(mainWindow)) {
				driver.switchTo().window(windowid);
			}
			if (driver.getCurrentUrl().equals("https://www.facebook.com/nopCommerce")) {
				Thread.sleep(2000);
				driver.findElement(By.id("_r_3_")).sendKeys("6305476755");
				Thread.sleep(2000);
				driver.findElement(By.id("_r_7_")).sendKeys("6305476755");
			}
		}
		
	}

}
