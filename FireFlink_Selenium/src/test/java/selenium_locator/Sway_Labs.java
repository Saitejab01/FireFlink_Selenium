package selenium_locator;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sway_Labs {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://saucedemo.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@name='user-name']")).sendKeys("standard_user");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("secret_sauce");
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
		List<WebElement> carts = driver.findElements(By.xpath("//button[text()='Add to cart']"));
		for(WebElement cart : carts) {
			cart.click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
			Thread.sleep(2000);
			driver.navigate().back();
			Thread.sleep(2000);
		}
		List<WebElement> removes = driver.findElements(By.xpath("//button[@class='btn btn_secondary btn_small btn_inventory ']"));
		for(WebElement remove : removes) {
			Thread.sleep(2000);
			remove.click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
			Thread.sleep(2000);
			driver.navigate().back();
		}
		
	}

}
