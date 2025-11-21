package javaScriptPopUps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class AlertPopUP{
	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.get("https://demoqa.com/alerts");
		Actions act = new Actions(driver);
		act.scrollByAmount(0, 300).perform();
		driver.findElement(By.id("alertButton")).click();
		driver.switchTo().alert().accept();
	}
}
