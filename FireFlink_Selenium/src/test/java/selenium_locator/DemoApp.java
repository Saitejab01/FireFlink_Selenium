package selenium_locator;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoApp {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
//		driver.get("https://demowebshop.tricentis.com/");
		driver.get("file:///C:/Users/User/Desktop/Program.html");
//		System.out.println(driver.findElement(By.xpath("//li[@id='topcartlink']/following-sibling::li/child::a[@href='/wishlist']")).getTagName());
//		System.out.println(driver.findElement(By.xpath("//li[@id='topcartlink']/following-sibling::li/child::a[@href='/wishlist']")).getAttribute("href"));
//		System.out.println(driver.findElement(By.xpath("//li[@id='topcartlink']/following-sibling::li/child::a[@href='/wishlist']")).getCssValue("color"));
//		System.out.println(driver.findElement(By.xpath("//li[@id='topcartlink']/following-sibling::li/child::a[@href='/wishlist']")).getSize());
//		System.out.println(driver.findElement(By.xpath("//li[@id='topcartlink']/following-sibling::li/child::a[@href='/wishlist']")).getSize().getHeight());
//		System.out.println(driver.findElement(By.xpath("//li[@id='topcartlink']/following-sibling::li/child::a[@href='/wishlist']")).getSize().getWidth());
//		System.out.println(driver.findElement(By.xpath("//li[@id='topcartlink']/following-sibling::li/child::a[@href='/wishlist']")).getLocation());
//		System.out.println(driver.findElement(By.xpath("//li[@id='topcartlink']/following-sibling::li/child::a[@href='/wishlist']")).getLocation().getX());
//		System.out.println(driver.findElement(By.xpath("//li[@id='topcartlink']/following-sibling::li/child::a[@href='/wishlist']")).getLocation().getY());
//		System.out.println(driver.findElement(By.xpath("//li[@id='topcartlink']/following-sibling::li/child::a[@href='/wishlist']")).getRect());
//		System.out.println(driver.findElement(By.xpath("//li[@id='topcartlink']/following-sibling::li/child::a[@href='/wishlist']")).getRect().getDimension());
//		System.out.println(driver.findElement(By.xpath("//li[@id='topcartlink']/following-sibling::li/child::a[@href='/wishlist']")).getRect().getHeight());
//		System.out.println(driver.findElement(By.xpath("//li[@id='topcartlink']/following-sibling::li/child::a[@href='/wishlist']")).getRect().getWidth());
//		System.out.println(driver.findElement(By.xpath("//li[@id='topcartlink']/following-sibling::li/child::a[@href='/wishlist']")).getRect().getPoint());
//		System.out.println(driver.findElement(By.xpath("//li[@id='topcartlink']/following-sibling::li/child::a[@href='/wishlist']")).getRect().getX());
//		System.out.println(driver.findElement(By.xpath("//li[@id='topcartlink']/following-sibling::li/child::a[@href='/wishlist']")).getRect().getY());
//		System.out.println(driver.findElement(By.xpath("//li[@id='topcartlink']/following-sibling::li/child::a[@href='/wishlist']")).isDisplayed());
//		Thread.sleep(5000);
//		System.out.println(driver.findElement(By.xpath("//input[@id='pollanswers-1']")).isSelected());
//		System.out.println(driver.findElement(By.xpath("//input[@id='pollanswers-2']")).isSelected());
//		System.out.println(driver.findElement(By.xpath("//input[@disabled]")).isEnabled());
		driver.manage().window().setSize(new Dimension(300, 300));
		driver.manage().window().setPosition(new Point(120,130));
//		driver.quit(); 
	}
}
