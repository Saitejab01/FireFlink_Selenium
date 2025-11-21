package selenium_locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DragAndDropAction {
	public static void main(String[] args) {
		WebDriverManager.edgedriver();
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/droppable");
		WebElement dragElement = driver.findElement(By.id("draggable"));
//		WebElement dropElement = driver.findElement(By.id("droppable"));
		Actions act = new Actions(driver);
//		act.scrollByAmount(0, 200).dragAndDrop(dragElement, dropElement).perform();
		act.scrollByAmount(0, 200).dragAndDropBy(dragElement, 100,100).perform();
	}
}
