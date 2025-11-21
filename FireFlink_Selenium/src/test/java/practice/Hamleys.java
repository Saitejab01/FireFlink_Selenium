package practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Hamleys {
	public static void main(String[] args) throws InterruptedException {
		 WebDriver driver = new ChromeDriver();
	        driver.get("https://hamleys.in/");
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        Actions act = new Actions(driver);
	        act.scrollToElement(driver.findElement(By.xpath("//a[.=' Store Locator']"))).perform();
	        act.click(driver.findElement(By.xpath("//a[.=' Store Locator']"))).perform();
	        WebDriverWait wdw = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wdw.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//p[.='Locate the nearest store(s)']"))));
	        Thread.sleep(5);
	        driver.findElement(By.id("OutletSearch")).sendKeys("hyderabad");
	        Thread.sleep(5);
	        driver.findElement(By.xpath("//li[contains(@class,'suggestions-list')]")).click();
	        Thread.sleep(2);
	        driver.findElement(By.xpath("//span[.='Search']")).click();
	        List<WebElement> places = driver.findElements(By.xpath("//div[@class='info-text']"));
	        for(WebElement place : places) {
	        	String area = place.getText().toLowerCase();
	        	if (area.contains("hyderabad")) {
					System.out.println("true");
				}else {
					System.out.println("false");
				}
	        }
	}
}
