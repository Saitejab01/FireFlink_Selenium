package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class YouTubeTest {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.youtube.com");
		driver.findElement(By.cssSelector("[name='search_query']")).sendKeys("koyila");
		driver.findElement(By.xpath("//button[@title='Search']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//yt-formatted-string[contains(text(),'Koyila Music')]")).click();
		for (int i = 0; i < 30; i++) {
			try {
				driver.findElement(By.xpath("//div[text()='Skip']")).click();
			}catch(Exception e) {
				
			}finally {
				Thread.sleep(2000);
			}
		}
	}
}
