package testCases;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class FlipKartByActionsClass {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com");
		Actions act = new Actions(driver);
//		Thread.sleep(2000);
//		driver.findElement(By.cssSelector("[type='submit']")).click();
//		List<WebElement> phones = driver.findElements(By.xpath("//div[@class='KzDlHZ']"));
//		for(WebElement phone:phones) {
//			System.out.println(phone.getText());
//		}
		act.sendKeys(driver.findElement(By.xpath("//input[@name='q']")),"phones",Keys.ENTER).perform();
		driver.findElements(By.xpath("//div[@class='KzDlHZ']")).forEach(ele->System.out.println(ele.getText()));
	}

}
