package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoWebShopLogin {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.cssSelector("[href=\"/login\"]")).click();
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		System.out.println(driver.findElement(By.xpath("//div[@class='validation-summary-errors']/child::span")).getText());
		System.out.println(driver.findElement(By.xpath("//div[@class='validation-summary-errors']/child::ul/child::*")).getText());
	}
}
