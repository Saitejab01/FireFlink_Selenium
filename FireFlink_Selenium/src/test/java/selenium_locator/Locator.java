package selenium_locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator {
	 
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		driver.findElement(By.cssSelector("input[id='user-name']")).sendKeys("standard_user");
		driver.findElement(By.cssSelector("input[name='password']")).sendKeys("secret_sauce");
		driver.findElement(By.cssSelector("[data-test='login-button']")).click();
		Thread.sleep(3000);
	
		for (int i = 3; i<=6; i++) {
			driver.findElement(By.xpath("(//button[text()='Add to cart'])["+i+"]")).click();
		}		
	}
}
