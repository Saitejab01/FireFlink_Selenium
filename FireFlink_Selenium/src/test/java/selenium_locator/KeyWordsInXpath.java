package selenium_locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class KeyWordsInXpath {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://openai.com/index/chatgpt/");
		driver.findElement(By.cssSelector("[data-analytics=try_chatgpt]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//p[@data-placeholder='Ask anything']")).sendKeys("hai hello");
	}
}
