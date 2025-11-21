package selenium_locator;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class DynamicDateSelection {

	
		public static void main(String[] args) throws InterruptedException {
			String dept = "Fri Jul 31 2026";
			WebDriver driver = new EdgeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.makemytrip.com/");
			Actions act = new Actions(driver);
			act.moveByOffset(10, 10).click().perform();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[.='From']")).click();
			act.sendKeys(driver.findElement(By.xpath("//input[@placeholder='From']")),"Bengaluru").perform();
			Thread.sleep(2000);
			act.sendKeys(Keys.ARROW_DOWN,Keys.ENTER).perform();
			driver.findElement(By.xpath("//span[.='To']")).click();
			act.sendKeys(driver.findElement(By.xpath("//input[@placeholder='To']")),"HYD").perform();
			Thread.sleep(2000);
			act.sendKeys(Keys.ARROW_DOWN,Keys.ENTER).perform();
			act.scrollByAmount(0, 200).perform();
			Thread.sleep(2000);
			while (true) {
				try {
					act.click(driver.findElement(By.xpath("//div[@aria-label='"+dept+"']"))).perform();
					break;
				} catch (Exception e) {
					act.click(driver.findElement(By.xpath("//span[@aria-label='Next Month']"))).perform();
				}
			}
		}
	}
