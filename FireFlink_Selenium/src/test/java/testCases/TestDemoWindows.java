package testCases;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class TestDemoWindows {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.get("https://demo.automationtesting.in/Windows.html");
		driver.findElement(By.xpath("//a[.='Open New Seperate Windows']")).click();
		driver.findElement(By.xpath("//button[@onclick='newwindow()']")).click();
		String mainId = driver.getWindowHandle();
		Set<String> ids = driver.getWindowHandles();
		for (String id : ids) {
			if (!id.equals(mainId)) {
				driver.switchTo().window(id);
			}
		}
		driver.findElement(By.xpath("//a[@href='/documentation']")).click();
		Actions act = new Actions(driver);
		act.scrollToElement(driver.findElement(By.xpath("//h5[.='Legacy']/following-sibling::p"))).perform();
		System.out.println(driver.findElement(By.xpath("//h5[.='Legacy']/following-sibling::p")).getText());
		driver.switchTo().window(mainId);
		driver.findElement(By.xpath("//a[@href='Register.html']")).click();
		act.sendKeys(driver.findElement(By.xpath("//input[@placeholder='First Name']")),"saiteja",Keys.TAB,"bandi",Keys.TAB,"NZB",Keys.TAB,"saiteja1@gmail.com",Keys.TAB,"9876543210",Keys.TAB).perform();
		act.click(driver.findElement(By.xpath("//input[@value='Male']"))).perform();
		act.click(driver.findElement(By.id("checkbox1"))).perform();
		driver.findElement(By.id("imagesrc")).sendKeys("C:\\\\Users\\\\User\\\\Desktop\\\\Selenium.txt");
		driver.findElement(By.tagName("multi-select")).click();
		List<WebElement> langs = driver.findElements(By.xpath("//a[@class='ui-corner-all']"));
		for (WebElement lang : langs) {
			if (lang.getText().equals("Italian") || lang.getText().equals("Hindi")) {
				lang.click();
			}
		}
		driver.findElement(By.xpath("//label[.='Skills']")).click();
		Thread.sleep(3000);
		Select select1 = new Select(driver.findElement(By.xpath("//select[@id='Skills']")));
		select1.selectByIndex(1);//		Select select2 = new Select(driver.findElement(By.xpath("//select[@id='countries']")));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].removeAttribute('required')",driver.findElement(By.xpath("//select[@id='countries']")));
//		select2.selectByIndex(0);
		driver.findElement(By.xpath("//span[@aria-labelledby='select2-country-container']")).click();
		act.sendKeys(Keys.ARROW_DOWN,Keys.ENTER,Keys.TAB,Keys.ARROW_DOWN,Keys.TAB,Keys.ARROW_DOWN,Keys.TAB,Keys.ARROW_DOWN,Keys.TAB,"Saiteja123",Keys.TAB,"Saiteja123",Keys.TAB,Keys.ENTER).perform();
		
	}
}
