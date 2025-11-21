package selenium_locator;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectClassOnFacebook {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =  new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
//		WebElement day = driver.findElement(By.id("day"));
//		Select obj1 = new Select(day);
//		obj1.selectByIndex(13);
//		WebElement month = driver.findElement(By.id("month"));
//		Select obj2 = new Select(month);
//		obj2.selectByValue("4");
//		WebElement year = driver.findElement(By.id("year"));
//		Select obj3 = new Select(year);
//		obj3.selectByVisibleText("1999");
//		
//		
//		System.out.println(obj1.isMultiple());
//		
//		List<WebElement> options = obj1.getOptions();
////		for (WebElement option : options) {
////			System.out.println(option.getAttribute("value"));
////		}
		driver.navigate().to("https://www.selenium.dev/selenium/web/formPage.html");
		WebElement list = driver.findElement(By.xpath("//select[@id='multi']"));
		Select obj4 =new Select(list);
		obj4.deselectAll();
		obj4.selectByVisibleText("Ham");
		obj4.selectByVisibleText("Onion gravy");
		System.out.println(obj4.isMultiple());
		List<WebElement> selectedOptions = obj4.getAllSelectedOptions();
		for (WebElement selected : selectedOptions) {
			System.out.println(selected.getText());
		}
		System.out.println(obj4.getFirstSelectedOption().getText());
		Thread.sleep(3000);
		WebElement wrap = obj4.getWrappedElement();
//		driver.quit();
		
	}

}
