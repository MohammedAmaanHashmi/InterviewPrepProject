package lti;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class ResponsiveTest {
    private WebDriver driver;
    private HashMap<String, Dimension> deviceMap = new HashMap<String, Dimension>() {{
        put("Pixel", new Dimension(412, 915));
        put("Tablet", new Dimension(1024, 1366));
        put("Desktop", new Dimension(2188, 1373));
    }};
    private WebDriverWait wait;

    @BeforeMethod(description = "Launching Chrome Browser")
    public void setup() {

        driver = new ChromeDriver();
        driver.get("C:\\Users\\Amaan\\IdeaProjects\\InterviewPrepProject\\src\\main\\java\\lti\\responsivetest.html");
        driver.manage().window().maximize();
        //If I want to pass a specific dimensions to the driver scripts!
        wait = new WebDriverWait(driver, Duration.ofSeconds(30L));

    }

    @Test(description = "Checking if the webpage is responsive or not")
    public void responsiveTest() {
        for (Map.Entry<String, Dimension> device : deviceMap.entrySet()) {
            System.out.println(device.getKey() + " " + device.getValue());
            if (device.getKey().equalsIgnoreCase("Pixel")) {
                driver.manage().window().setSize(device.getValue());
                System.out.println("Running Tests for pixel");
                WebElement hamburgerIconElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("hamburger")));
                Assert.assertTrue(hamburgerIconElement.isDisplayed());
                hamburgerIconElement.click();
                WebElement menuItems = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nav-desktop")));
                Assert.assertTrue(menuItems.isDisplayed());

            } else if (device.getKey().equalsIgnoreCase("Tablet")) {
                driver.manage().window().setSize(device.getValue());
                System.out.println("Running Tests for Tablet");
            } else if (device.getKey().equalsIgnoreCase("Desktop")) {
                driver.manage().window().setSize(device.getValue());
                System.out.println("Running Tests for Desktop");
            }
        }
    }

}
