package selenium_locator;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class App7 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
//		driver.manage().window().setPosition(new Point(200,300));
//		System.out.println(driver.manage().window().getPosition());
//		System.out.println(driver.getTitle());
//		System.out.println(driver.getCurrentUrl());
//		System.out.println(driver.getPageSource());
//		System.out.println(driver.getWindowHandle());
//		System.out.println(driver.getWindowHandles());
//		driver.close();
//		driver.quit();
//		driver.manage()
//		driver.navigate();
//		driver.switchTo();
		
		
//		WebElement Methods
		//Getters
//		System.out.println(driver.findElement(By.className("ico-register")).getText());
//		System.out.println(driver.findElement(By.className("ico-register")).getCssValue("color"));
//		System.out.println(driver.findElement(By.className("ico-register")).getAttribute("class"));
//		System.out.println(driver.findElement(By.className("ico-register")).getLocation());
//		System.out.println(driver.findElement(By.className("ico-register")).getLocation().getX());
//		System.out.println(driver.findElement(By.className("ico-register")).getLocation().getY());
//		System.out.println(driver.findElement(By.className("ico-register")).getSize());
//		System.out.println(driver.findElement(By.className("ico-register")).getSize().getHeight());
//		System.out.println(driver.findElement(By.className("ico-register")).getSize().getWidth());
//		System.out.println(driver.findElement(By.className("ico-register")).getTagName());
//		System.out.println(driver.findElement(By.className("ico-register")).getRect());
//		System.out.println(driver.findElement(By.className("ico-register")).getRect().getX());
//		System.out.println(driver.findElement(By.className("ico-register")).getRect().getY());
//		System.out.println(driver.findElement(By.className("ico-register")).getRect().getHeight());
//		System.out.println(driver.findElement(By.className("ico-register")).getRect().getWidth());
//		System.out.println(driver.findElement(By.className("ico-register")).getRect().getDimension());
//		System.out.println(driver.findElement(By.className("ico-register")).getRect().getPoint());
//		driver.findElement(By.className("ico-register"));
		
		//Actions
//		driver.findElement(By.className("ico-register")).click();
//		driver.findElement(By.className("ico-register")).sendKeys(args);
//		driver.findElement(By.className("ico-register")).submit();
//		driver.findElement(By.className("ico-register")).clear();
		
		//Verification
//		driver.findElement(By.className("ico-register")).isDisplayed();
//		driver.findElement(By.className("ico-register")).isEnabled();
//		driver.findElement(By.className("ico-register")).isSelected();
		
		driver.quit();
	}

}   
