package testCases;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.locators.RelativeLocator;

public class ApplyLeavesTestCase {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(5000);
		WebElement un = driver.findElement(By.cssSelector("[name='username']"));
		Actions act = new Actions(driver);
		act.sendKeys(un,"Admin",Keys.TAB,"admin123",Keys.ENTER).perform();
		Thread.sleep(5000);
		act.click(driver.findElement(By.xpath("//a[@href='/web/index.php/leave/viewLeaveModule']"))).perform();
		Thread.sleep(5000);
		act.sendKeys(driver.findElement(RelativeLocator.with(By.tagName("input")).below(By.xpath("//label[.='From Date']/parent::div"))),Keys.BACK_SPACE,Keys.BACK_SPACE,Keys.BACK_SPACE,Keys.BACK_SPACE,Keys.BACK_SPACE,Keys.BACK_SPACE,Keys.BACK_SPACE,Keys.BACK_SPACE,Keys.BACK_SPACE,Keys.BACK_SPACE,"2025-27-05").perform();
		driver.findElement(RelativeLocator.with(By.tagName("input")).below(By.xpath("//label[.='From Date']/parent::div"))).click();
		act.sendKeys(driver.findElement(RelativeLocator.with(By.tagName("input")).below(By.xpath("//label[.='To Date']/parent::div"))),Keys.BACK_SPACE,Keys.BACK_SPACE,Keys.BACK_SPACE,Keys.BACK_SPACE,Keys.BACK_SPACE,Keys.BACK_SPACE,Keys.BACK_SPACE,Keys.BACK_SPACE,Keys.BACK_SPACE,Keys.BACK_SPACE,"2025-30-05").perform();
		driver.findElement(RelativeLocator.with(By.tagName("input")).below(By.xpath("//label[.='To Date']/parent::div"))).click();
		WebElement select = driver.findElement(By.xpath("//label[.='Show Leave with Status']/parent::div/following-sibling::div/descendant::div[text()='-- Select --']"));
		act.click(select).sendKeys(Keys.ARROW_DOWN,Keys.ENTER).click(driver.findElement(By.xpath("//span[.='Pending Approval ']//i"))).sendKeys(Keys.TAB,Keys.ARROW_DOWN,Keys.ARROW_DOWN,Keys.ENTER,Keys.TAB,"s").perform();
		Thread.sleep(3000);
		act.sendKeys(Keys.ARROW_DOWN,Keys.ENTER,Keys.TAB,Keys.ARROW_DOWN,Keys.ENTER,Keys.TAB).click(driver.findElement(By.xpath("//label[@data-v-8e4757dc]//input"))).sendKeys(Keys.ENTER).perform();
		Thread.sleep(3000);
		driver.findElements(By.xpath("//p[.='Info']/..//*")).forEach(ele->System.out.println(ele.getText()));
		}
}
