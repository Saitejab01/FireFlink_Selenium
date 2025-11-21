package HiddenDivisionPopUp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class FileUploadPopUp {
	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.shine.com/registration/");
		driver.findElement(By.xpath("//input[@type='file']")).sendKeys("C:\\Users\\User\\Desktop\\Selenium.txt");
	}
}
