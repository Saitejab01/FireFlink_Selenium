package jsExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollOperation {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
//		driver.manage().window().maximize();
		driver.get("https://makemytrip.com/");
		Actions act = new Actions(driver);
		act.moveByOffset(10, 10).click().perform();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0,500)", "");
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0,-500);", "");
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(500,0);", "");
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(-500,0);", "");
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0,document.body.scrollHeight);", "");
		js.executeScript("window.scrollTo(0,-document.body.scrollHeight);", "");
		js.executeScript("document.title", "");
		Thread.sleep(2000);
		WebElement ele = driver.findElement(By.xpath("//p[.='Unlock Lesser-Known Wonders of India ']"));
		js.executeScript("arguments[0].scrollIntoView()", ele);
	}
}
