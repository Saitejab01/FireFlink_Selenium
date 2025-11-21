package selenium_locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.WheelInput.ScrollOrigin;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ScrollWithInWebElement {

	public static void main(String[] args) {
		WebDriverManager.edgedriver();
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.w3schools.com/howto/howto_css_menu_horizontal_scroll.asp");
		Actions act = new Actions(driver);
		act.scrollFromOrigin(ScrollOrigin.fromElement(driver.findElement(By.xpath("//div[@class='horscroll']"))), 300, 0).perform();
	}

}
