import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AutifyFeildValidation {

    WebDriver driver;

    @BeforeClass
    public void setUp() {
   	 WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://autify.com/");
   }


    @Test
    public void verifyMandatoryFieldValidation() throws InterruptedException {
    	WebDriverWait wait = new WebDriverWait(driver, 20);
        WebElement AutifyNexus = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@class='nav-links-white-footer' and @href='https://autify.com/products/autify-nexus']")));
        AutifyNexus.click();
        WebElement startFreeTrialBtn = driver.findElement(By.xpath("//input[@value='Launch My Trial']"));
        System.out.println("Button Found Window Title: ");
        startFreeTrialBtn.click();
        // Step 4: Verify validation message
        WebElement validationMsg = driver.findElement(By.xpath("//label[text()='Please complete all required fields.']"));
        Assert.assertTrue(validationMsg.isDisplayed(), "Validation message is NOT displayed!");

        System.out.println("Validation message displayed: " + validationMsg.getText());
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
