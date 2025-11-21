package selenium_locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class SVGTags {
	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.tricentis.com/");
		Actions act = new Actions(driver);
		act.scrollByAmount(0, 5000).perform();
		driver.findElement(By.xpath("//*[local-name()='svg']/parent::a[@title='Facebook']//*[local-name()='svg']")).click();
	}
}
