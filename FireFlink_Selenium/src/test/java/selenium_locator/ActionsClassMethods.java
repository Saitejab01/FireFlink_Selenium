package selenium_locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsClassMethods {

	public static void main(String[] args) throws InterruptedException {
		//launch the browser
		WebDriver driver = new ChromeDriver();
		//load the url
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/buttons");
		
		WebElement btn1 = driver.findElement(By.xpath("//button[.='Click Me']"));
		Actions action = new Actions(driver);
		action.click(btn1).perform();
		System.out.println("clicked");
//		Thread.sleep(3000);
		WebElement btn2 = driver.findElement(By.xpath("//button[.='Double Click Me']"));
		action.doubleClick(btn2).perform();
		System.out.println("Double clicked");
		
		WebElement btn3 = driver.findElement(By.id("rightClickBtn"));
		action.contextClick(btn3).perform();
		System.out.println("Right clicked");
		
	}

}
