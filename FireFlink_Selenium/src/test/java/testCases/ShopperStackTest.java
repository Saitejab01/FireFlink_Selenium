package testCases;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShopperStackTest {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =  new ChromeDriver();
		driver.get("https://shoppersstack.com/");
		Thread.sleep(20000);
		driver.findElement(By.className("featuredProducts_cardBody__l4gLE")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("compare")).click();
		String mainWindow = driver.getWindowHandle();
		Set<String> windows = driver.getWindowHandles();
		for (String s : windows) {
			if (!s.equals(mainWindow)) {
				driver.switchTo().window(s).close();
				Thread.sleep(3000);
//				driver.switchTo().window(mainWindow);
			}
		}
		driver.switchTo().window(mainWindow);
	}
}
