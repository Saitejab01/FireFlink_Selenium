package practice;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class CanvasDragAndDrop {

	public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        JavascriptExecutor js = (JavascriptExecutor) driver;

        driver.get("https://johnfireflink.github.io./canvasWeb/");
        js.executeScript("document.body.style.zoom='110%'"); 
        Thread.sleep(2000); 

        WebElement sourceCanvas = driver.findElement(By.id("loginCanvas"));
        WebElement targetCanvas = driver.findElement(By.id("dropCanvas"));

        performCanvasDrag(driver, sourceCanvas, targetCanvas, 84, 16, 22, 38);
        Thread.sleep(1500);
        performCanvasDrag(driver, sourceCanvas, targetCanvas, 83, 34, 51, 36);
        Thread.sleep(1500);
    }

    public static void performCanvasDrag(WebDriver driver, WebElement sourceCanvas, WebElement targetCanvas,
                                         double x1Percent, double y1Percent, double x2Percent, double y2Percent) {

        Point sourceLoc = sourceCanvas.getLocation();
        Dimension sourceSize = sourceCanvas.getSize();

        Point targetLoc = targetCanvas.getLocation();
        Dimension targetSize = targetCanvas.getSize();

        // Calculate exact coordinates
        int x1 = (int) (sourceLoc.getX() + (x1Percent / 100.0) * sourceSize.getWidth());
        int y1 = (int) (sourceLoc.getY() + (y1Percent / 100.0) * sourceSize.getHeight());

        int x2 = (int) (targetLoc.getX() + (x2Percent / 100.0) * targetSize.getWidth());
        int y2 = (int) (targetLoc.getY() + (y2Percent / 100.0) * targetSize.getHeight());

        String script =
                "function triggerMouseEvent(type, x, y) {" +
                "  var ev = new MouseEvent(type, {" +
                "    view: window," +
                "    bubbles: true," +
                "    cancelable: true," +
                "    clientX: x," +
                "    clientY: y," +
                "    button: 0" +
                "  });" +
                "  document.elementFromPoint(x, y).dispatchEvent(ev);" +
                "}" +
                "triggerMouseEvent('mousemove', " + x1 + ", " + y1 + ");" +
                "triggerMouseEvent('mousedown', " + x1 + ", " + y1 + ");" +
                "triggerMouseEvent('mousemove', " + x2 + ", " + y2 + ");" +
                "setTimeout(function() {" +
                "  triggerMouseEvent('mouseup', " + x2 + ", " + y2 + ");" +
                "}, 200);";

        ((JavascriptExecutor) driver).executeScript(script);

        System.out.printf("Dragged from (%d, %d) to (%d, %d)%n", x1, y1, x2, y2);
    }
}
