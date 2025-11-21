package practice;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class JecFishClosedShadowHandler {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Step 1️⃣ Load blank page to inject hook early
        driver.get("about:blank");

        // Step 2️⃣ Intercept closed Shadow DOMs
        js.executeScript("""
            (function() {
                const orig = Element.prototype.attachShadow;
                Element.prototype.attachShadow = function(init) {
                    const shadow = orig.call(this, init);
                    if (init.mode === 'closed') {
                        this._shadowRoot = shadow;
                        console.warn('Intercepted closed shadow root:', this);
                    }
                    return shadow;
                };
            })();
        """);

        // Step 3️⃣ Navigate to actual demo site
        driver.navigate().to("https://jec.fish/demo/shadow-open-close?utm_source=chatgpt.com");

        Thread.sleep(3000); // wait for DOM + shadows to build

        // Step 4️⃣ Find the closed shadow host
        WebElement closedHost = driver.findElement(By.cssSelector("[msg=\"haa\"]"));

        // Step 5️⃣ Access the now-exposed closed shadow root
     // Find a clickable element inside the closed shadow root, e.g., a button
        WebElement closedButton = (WebElement) js.executeScript(
            "return arguments[0]._shadowRoot ? arguments[0]._shadowRoot.querySelector('button') : null;",
            closedHost
        );

        // Click it if it exists
        if (closedButton != null) {
            closedButton.click();
            System.out.println("✅ Button inside closed shadow clicked!");
        } else {
            System.out.println("❌ Could not find button inside closed shadow root.");
        }
    }
}
