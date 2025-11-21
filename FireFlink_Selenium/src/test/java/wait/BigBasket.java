package wait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.WheelInput.ScrollOrigin;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BigBasket {
	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.bigbasket.com/");
//		WebElement logo = driver.findElement(By.xpath());
//		if (logo.isDisplayed()) {
//			System.out.println("YOU ARE WELCOME PAGE");
//		}
		driver.findElement(By.xpath("//button[@id='headlessui-menu-button-:Ramkj6:']")).click();
		WebElement electronic = driver.findElement(By.xpath("//button[@id='headlessui-menu-button-:Ramkj6:']/following::div[@id='headlessui-menu-items-:Rimkj6:']/child::nav/descendant::li[.=\"Electronics\"]/child::a"));
		if (electronic.isDisplayed()) {
			System.out.println("shop by clicked");
		}
		Actions act = new Actions(driver);
		WebElement pan = driver.findElement(By.xpath("//button[@id='headlessui-menu-button-:Ramkj6:']/following::div[@id='headlessui-menu-items-:Rimkj6:']/child::nav/descendant::li[.=\"Paan Corner\"]/child::a"));
//		act.scrollFromOrigin(ScrollOrigin.fromElement(driver.findElement(By.xpath("//ul[@class='jsx-1259984711 w-56 px-2.5 bg-darkOnyx-800 text-silverSurfer-100 rounded-l-xs max-h-120 overflow-y-auto scroll-smooth']"))), 0, 50).moveToElement(pan).perform();
		act.scrollToElement(pan).moveToElement(pan).perform();
//		pan.click();
//		;
		WebElement smoke = driver.findElement(By.xpath("//a[.='Smoking Supplies']"));
		smoke.click();
		 WebElement add = driver.findElement(By.xpath("//h3[.='Detox Lung Cleanser & Smoking Cessation Tablets, Strawberry']/../../../..//button[.='Add']"));
		 act.scrollToElement(add).perform();
		 add.click();
		 WebElement pop = driver.findElement(By.xpath("//p[.='An item has been added to your basket successfully']"));
		 if (pop.isDisplayed()) {
			 System.out.println(pop.getText());
		}
		 driver.quit();
	}
}
