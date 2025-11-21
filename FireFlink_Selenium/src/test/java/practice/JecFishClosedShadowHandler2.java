package practice;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chromium.ChromiumDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class JecFishClosedShadowHandler2 {
    public static void main(String[] args) throws InterruptedException {
    	  ChromeDriver driver = new ChromeDriver();

          // Inject JS before page loads — forces all shadow roots to open
          Map<String, Object> params = new HashMap<>();
          params.put("source","(function() {\r\n"
          		+ "  const orig = Element.prototype.attachShadow;\r\n"
          		+ "  Element.prototype.attachShadow = function(init) {\r\n"
          		+ "    // Force 'open' mode even if component requests 'closed'\r\n"
          		+ "    const newInit = Object.assign({}, init, { mode: 'open' });\r\n"
          		+ "    const shadow = orig.call(this, newInit);\r\n"
          		+ "\r\n"
          		+ "    // Optionally, mark or store the host for debugging\r\n"
          		+ "    console.log('Forced open shadow on:', this);\r\n"
          		+ "\r\n"
          		+ "    return shadow;\r\n"     
          		+ "  };\r\n"
          		+ "})();"
          );

          ((ChromiumDriver) driver)
                  .executeCdpCommand("Page.addScriptToEvaluateOnNewDocument", params);
          driver.manage().window().maximize();

          // Load the demo page
          driver.get("https://jec.fish/demo/shadow-open-close?utm_source=chatgpt.com");

          WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

          // ✅ Find the actual closed shadow host element
          WebElement host = wait.until(ExpectedConditions.presenceOfElementLocated(
                  By.cssSelector("closed-dom[msg='haa']")));

          JavascriptExecutor js = (JavascriptExecutor) driver;

          // Check if shadow root is available
          Object hasShadow = js.executeScript("return !!arguments[0].shadowRoot;", host);
          if (!(Boolean) hasShadow) {
              System.out.println("⏳ Shadow root not yet attached. Waiting...");
              Thread.sleep(2000);
          }

          // Print inner HTML from inside shadow root
          String shadowHtml = (String) js.executeScript(
                  "return arguments[0].shadowRoot ? arguments[0].shadowRoot.innerHTML : 'No shadow root';", host);
          System.out.println("\n🔍 Shadow DOM inner HTML:\n" + shadowHtml);

          // Find button inside the formerly closed shadow DOM
          WebElement innerButton = (WebElement) js.executeScript(
                  "return arguments[0].shadowRoot ? arguments[0].shadowRoot.querySelector('button') : null;", host);

          if (innerButton != null) {
              innerButton.click();
              System.out.println("✅ Button inside shadow root clicked successfully!");
          } else {
              System.out.println("⚠️ No <button> element found inside the shadow root.");
          }
           }
}
