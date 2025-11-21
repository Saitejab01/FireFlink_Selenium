package selenium_locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ScrollTillElement {
	public static void main(String[] args) {
		WebDriverManager.edgedriver();
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/tool-tips");
		Actions act = new Actions(driver);
		act.scrollToElement(driver.findElement(By.xpath("//a[.='1.10.32']"))).perform();
	}
}
