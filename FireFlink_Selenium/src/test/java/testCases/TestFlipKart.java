package testCases;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.locators.RelativeLocator;

public class TestFlipKart {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.flipkart.com");
		driver.findElement(By.xpath("//input[@name='q']")).sendKeys("iphone");
		driver.findElement(By.xpath("//*[local-name()='svg' and @xmlns='http://www.w3.org/2000/svg']")).click();
		Thread.sleep(2000);
		System.out.println(driver.findElement(By.xpath("//li[contains(text(),'12MP')]/../../..")).getText());
		driver.findElement(By.xpath("//li[contains(text(),'12MP')]")).click();
		String mainWindowId = driver.getWindowHandle();
		Set<String> IDS = driver.getWindowHandles();
		for(String id : IDS) {
			if (!id.equals(mainWindowId)) {
				driver.switchTo().window(id);
			}
		}
		System.out.println(driver.findElement(By.xpath("//div[.='Buy without Exchange']/following-sibling::div")).getText());
		Actions act = new Actions(driver);
		act.scrollToElement(driver.findElement(RelativeLocator.with(By.tagName("li")).toRightOf(By.xpath("//td[.='Model Number']")))).perform();
		Thread.sleep(2000);
		System.out.println(driver.findElement(RelativeLocator.with(By.tagName("li")).toRightOf(By.xpath("//td[.='Model Number']"))).getText());
	}

}
