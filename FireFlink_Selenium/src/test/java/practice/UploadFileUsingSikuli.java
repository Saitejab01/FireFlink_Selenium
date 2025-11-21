package practice;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.sikuli.script.FindFailed;
import org.sikuli.script.Pattern;
import org.sikuli.script.Screen;

public class UploadFileUsingSikuli {
	public static void main(String[] args) throws FindFailed, InterruptedException {
		WebDriver driver = new ChromeDriver();
        driver.get("https://ps.uci.edu/~franklin/doc/file_upload.html");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        Screen scr = new Screen();
        	Pattern choosefile = new Pattern("C:\\Users\\User\\Desktop\\imgs\\ChooseFile.PNG");
        	Pattern Desktop = new Pattern("C:\\Users\\User\\Desktop\\imgs\\Desktop.PNG");
            Pattern fileName = new Pattern("C:\\Users\\User\\Desktop\\imgs\\FileName.PNG");
            Pattern openBtn = new Pattern("C:\\Users\\User\\Desktop\\imgs\\OpenBtn.PNG");
            scr.wait(choosefile, 2);
            scr.click(choosefile);
            scr.wait(Desktop, 2);
            scr.click(Desktop);
            scr.wait(fileName, 2);
            scr.type(fileName, "API token.txt");
            scr.wait(openBtn, 2);
            scr.click(openBtn);
            Thread.sleep(Duration.ofSeconds(10));
            driver.quit();

	}

}
