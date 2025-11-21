package selenium_locator;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

import io.github.bonigarcia.wdm.WebDriverManager;
public class TakeScreenShotPractice {
	public static void main(String[] args) throws IOException {
		WebDriverManager.edgedriver();
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/droppable");
		Actions act = new Actions(driver);
		act.scrollByAmount(0, 500);
//		take screen shot of webpage
		TakesScreenshot ts = (TakesScreenshot) driver;
		File scr = ts.getScreenshotAs(OutputType.FILE);
		File des = new File(".\\screenshots\\s1.png");
		FileHandler.copy(scr, des);
		
		//take ScreenShot of WebElement
		WebElement ele = driver.findElement(By.id("droppable"));
		File scr1 = ele.getScreenshotAs(OutputType.FILE);
		File des1 = new File(".\\screenshots\\s2.png");
		FileHandler.copy(scr1, des1);
	}
}
