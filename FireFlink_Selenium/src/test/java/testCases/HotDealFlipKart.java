package testCases;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class HotDealFlipKart {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		WebElement fashion = driver.findElement(By.xpath("//span[.='Fashion']/child::span[.='Fashion']"));
		Actions act = new Actions(driver);
		act.moveToElement(fashion).perform();
		Thread.sleep(2000);
		act.moveToElement(driver.findElement(By.xpath("//a[.='Men Footwear']"))).moveToElement(driver.findElement(By.xpath("//a[.='All']"))).click().perform();
		driver.findElement(By.xpath("//div[.='Price -- Low to High']")).click();
		Thread.sleep(2000);
		driver.findElements(By.xpath("//div[.='Hot Deal']/..//a[@class='WKTcLC']")).forEach(ele->System.out.println(ele.getText()));
		
	}

}
