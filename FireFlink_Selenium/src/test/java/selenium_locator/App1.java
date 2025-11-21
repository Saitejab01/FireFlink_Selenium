package selenium_locator;

import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class App1 {

	public static void main(String[] args) throws InterruptedException {
		String [] games = {"Ghost of Tshushima","Last of Us pc","Spider-man pc"};
		String [] xpaths = {"//img[@src='https://m.media-amazon.com/images/I/815tnE6uJ4L._AC_UY218_.jpg']","//img[@src='https://m.media-amazon.com/images/I/51G+PW49HpL._AC_UY218_.jpg']","Spider-man pc"};
		WebDriver driver = new ChromeDriver();
		driver.get("https://amazon.com");
		driver.navigate().refresh();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@data-action-type='DISMISS']")).click();
		for (int i = 0; i < 2; i++) {
			driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys(games[i]);
			driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
			driver.findElement(By.xpath(xpaths[i])).click();
			driver.findElement(By.xpath("//input[@aria-labelledby='platform_for_display_2-announce']")).click();
			Thread.sleep(3000);
			driver.findElement(By.xpath("//input[@id='add-to-cart-button']")).click();
			Thread.sleep(3000);
			driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).clear();
			
		}
		driver.quit();
		
	}

}
