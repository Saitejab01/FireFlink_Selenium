package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropTestCase1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/droppable");
		Actions act = new Actions(driver);
		act.scrollByAmount(0, 300).perform();
		driver.findElement(By.cssSelector("[id=droppableExample-tab-accept]")).click();
		Thread.sleep(4000);
		act.dragAndDrop(driver.findElement(By.xpath("//div[@id='acceptable']")), driver.findElement(By.xpath("(//div[@id='droppable'])[2]"))).perform();
		driver.navigate().refresh();
		Thread.sleep(2000);
		act.scrollByAmount(0, 300).perform();
		driver.findElement(By.cssSelector("[id=droppableExample-tab-accept]")).click();
		act.dragAndDrop(driver.findElement(By.xpath("//div[@id='notAcceptable']")), driver.findElement(By.xpath("(//div[@id='droppable'])[2]"))).perform();
		Thread.sleep(2000);
		act.scrollByAmount(0, 300).perform();
		driver.findElement(By.cssSelector("[id=droppableExample-tab-preventPropogation]")).click();
		act.dragAndDrop(driver.findElement(By.xpath("//div[@id='dragBox']")), driver.findElement(By.xpath("//div[@id='notGreedyDropBox']"))).perform();
		Thread.sleep(2000);
		act.scrollByAmount(0, 300).perform();
		driver.findElement(By.cssSelector("[id=droppableExample-tab-revertable]")).click();
		act.dragAndDrop(driver.findElement(By.xpath("//div[@id='revertable']")), driver.findElement(By.xpath("(//div[@id='droppable'])[3]"))).perform();
		Thread.sleep(2000);
		act.scrollByAmount(0, 300).perform();
		driver.findElement(By.cssSelector("[id=droppableExample-tab-revertable]")).click();
		act.dragAndDrop(driver.findElement(By.xpath("//div[@id='notRevertable']")), driver.findElement(By.xpath("(//div[@id='droppable'])[3]"))).perform();
		
		driver.quit();
	}

}
