package jsExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class DisabledHandeling {
	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://letcode.in/edit");
		//disabled Element
		WebElement element = driver.findElement(By.id("noEdit"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,300)", "");
//		js.executeScript("arguments[0].value='FIREFLINK'", element);
		js.executeScript("arguments[0].removeAttribute('disabled')", element);
		element.sendKeys("saiteja");
	}
}
