package selenium_locator;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class App5 {
	public static void main(String[] args) {
		WebDriver driver =new ChromeDriver();
		driver.get("https://demoqa.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//h5[text()='Forms']")).click();
		driver.findElement(By.xpath("//span[text()='Practice Form']")).click();
		driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("saiteja");
		driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys("bandi");
		driver.findElement(By.xpath("//input[@id='userEmail']")).sendKeys("saiteja@gmail.com");
		driver.findElement(By.xpath("//label[@for='gender-radio-1']")).click();
		driver.findElement(By.xpath("//div[@class='col-md-9 col-sm-12']/child::input[@id='userNumber']")).sendKeys("1234567890");
		
		
	}
}
