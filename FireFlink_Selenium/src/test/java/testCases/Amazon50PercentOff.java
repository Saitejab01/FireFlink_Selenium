package testCases;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class Amazon50PercentOff {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in");
		if (driver.findElement(By.xpath("//button['Continue shopping']")).getText().equals("Continue shopping")) {
			driver.findElement(By.xpath("//button['Continue shopping']")).click();
		}
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		driver.findElement(By.xpath("//a[contains(text(),'Today')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[.='Trending deals']")).click();
		Thread.sleep(2000);
		act.scrollByAmount(0, 800).perform();
		List<WebElement> titles = driver.findElements(By.xpath("//span[@class='a-size-mini' and contains(text(),'%')]"));
		int count=0;
		for (WebElement title : titles) {
			double percent = 0;
			if(count<titles.size()){
				count++;
			}
			try {
				String tagLine = driver.findElement(By.xpath("(//span[@class='a-size-mini']/../../../../..//span[@style='height: 2.6em;'])["+count+"]")).getText();
				String per = title.getText().replaceAll("[^0-9.]", "");
				percent = Double.parseDouble(per);
				if (percent>49.9) {
					System.out.println(tagLine);
					System.out.println(percent);
					System.out.println("----------------------------------------------------");
				}
			}catch(Exception e) {
				continue;
			}
		}
	}
	
}
