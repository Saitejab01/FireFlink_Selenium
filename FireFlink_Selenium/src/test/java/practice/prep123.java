package practice;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;

public class prep123 {

	public void name() {
		String title="asdfghjkl";
		WebDriver driver = null;
		Set<String> childWins = driver.getWindowHandles();
		for (String child:childWins) {
			String childTitle = driver.switchTo().window(child).getTitle();
			if (childTitle.contains(title)) {
				break;  
			}
		}
	}
}
