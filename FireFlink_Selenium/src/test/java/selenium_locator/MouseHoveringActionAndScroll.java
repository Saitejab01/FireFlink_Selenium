package selenium_locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MouseHoveringActionAndScroll {

	public static void main(String[] args) {
		WebDriverManager.edgedriver();
		WebDriver driver = new EdgeDriver();
		driver.get("https://demoqa.com/tool-tips");
		WebElement hover = driver.findElement(By.xpath("//button[.='Hover me to see']"));
		Actions act = new Actions(driver);
		act.scrollByAmount(0, 200).perform();
		act.moveToElement(hover).perform();
	}

}
