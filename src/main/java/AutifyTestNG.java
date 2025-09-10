import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.util.Set;

public class AutifyTestNG {

    WebDriver driver;
    String parentWindow;

    @BeforeClass
    public void setUp() {
    	 WebDriverManager.chromedriver().setup();
         driver = new ChromeDriver();
         driver.manage().window().maximize();
         driver.get("https://autify.com/");
         parentWindow = driver.getWindowHandle();
    }

    @Test
    public void verifyChildWindowTitle() throws InterruptedException {
    	 Assert.assertNotNull(driver, "WebDriver was not initialized!");
        // Click Start Free Trial button
     	WebDriverWait wait = new WebDriverWait(driver, 20);
        WebElement AutifyNexus = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@class='nav-links-white-footer' and @href='https://autify.com/products/autify-nexus']")));
        AutifyNexus.click();
    	WebElement FName = driver.findElement(By.id("firstname-dab7d20e-41ef-4f64-895d-5edcf8dfb119"));
    	FName.sendKeys("FirtName");
    	WebElement LName = driver.findElement(By.id("lastname-dab7d20e-41ef-4f64-895d-5edcf8dfb119"));
    	LName.sendKeys("LastName");
    	WebElement Email = driver.findElement(By.id("email-dab7d20e-41ef-4f64-895d-5edcf8dfb119"));
    	Email.sendKeys("test@gmail.com");
    	WebElement Cname = driver.findElement(By.id("company-dab7d20e-41ef-4f64-895d-5edcf8dfb119"));
    	Cname.sendKeys("Apple");
    	WebElement JTitle = driver.findElement(By.id("jobtitle-dab7d20e-41ef-4f64-895d-5edcf8dfb119"));
    	JTitle.sendKeys("CEO");
    	WebElement Accept = driver.findElement(By.id("autify_next_trial_terms-dab7d20e-41ef-4f64-895d-5edcf8dfb119"));
    	Accept.click();
        WebElement startFreeTrialBtn = driver.findElement(By.xpath("//input[@value='Launch My Trial']"));
        System.out.println("Button Found Window Title: ");
        startFreeTrialBtn.click();
        Thread.sleep(3000);
        Set<String> allWindows = driver.getWindowHandles();
        for (String window : allWindows) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);

                // Verify child window title (assertion)
                String childTitle = driver.getTitle();
                System.out.println("Child Window Title: " + childTitle);
                Assert.assertTrue(childTitle.toLowerCase().contains("autify"), "Child window title validation failed!");
                driver.close();
                driver.switchTo().window(parentWindow);
            }
        }

        // Verify parent is still active
        String parentTitle = driver.getTitle();
        System.out.println("Parent Window Title: " + parentTitle);
        Assert.assertTrue(parentTitle.toLowerCase().contains("autify"), "Parent window title validation failed!");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
