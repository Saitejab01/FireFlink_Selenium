package wait;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class MyWaitTime {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.flipkart.com");	
		myWait(driver.findElement(By.xpath("//div[@type]")));
	}
	public static void myWait(WebElement ele) throws InterruptedException {
		int count =0 ;
		while (count<10) {
			try {
				ele.click();
				break;
			} catch (Exception e) {
				count++;
				Thread.sleep(1000);
			}
		}
	}
}
