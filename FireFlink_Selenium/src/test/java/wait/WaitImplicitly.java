package wait;

import java.awt.AWTException;
import java.awt.Robot;
import java.time.Duration;
import java.util.*;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

public class WaitImplicitly {
	public static void main(String[] args) throws AWTException {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Actions act = new Actions(driver);
		Robot r = new Robot();
		r.keyPress(123);
	}
}
