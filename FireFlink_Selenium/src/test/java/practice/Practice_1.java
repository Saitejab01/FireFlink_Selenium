package practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.tigervnc.vncviewer.FileUtils;

public class Practice_1 {

	public static void main(String[] args) {
		RemoteWebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(10000));
		driver.get("https://www.flipkart.com");
		driver.findElement(By.name("q")).sendKeys("mobiles");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		List<WebElement> compares = driver.findElements(By.xpath("//span[.='Add to Compare']"));
		Actions act = new Actions(driver);
		for (WebElement ele : compares) {
			try {
				ele.click();
			} catch (Exception e) {
				act.scrollToElement(ele);
				ele.click();
			}
		}
		
	}

}
