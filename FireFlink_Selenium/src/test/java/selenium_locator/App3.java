package selenium_locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class App3 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://chatgpt.com");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//span[text()='Attach']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//div[@role='menuitem'])[1]")).click();
		Thread.sleep(10000);
		driver.findElement(By.xpath("//*[@id=\"RInW4\"]/div/label/input")).click();
		
//		Thread.sleep(5000);
//		driver.quit(); 
	}
}
