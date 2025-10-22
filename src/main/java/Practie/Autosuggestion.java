package Practie;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class Autosuggestion {

    private WebDriver driver;

    @BeforeMethod(description = "Launching the browser")
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://www.countries-ofthe-world.com/capitals-of-the-world.html");
        driver.manage().window().maximize();
    }


    @Test(description = "Get the capital City")
    public void getTheCapitalCity() {
        String capitalCity = driver.findElement(By.xpath("(//td[text()='Australia']/parent::tr//td)[2]")).getText();
        System.out.println(capitalCity);
    }

    @Test(description = "Get all countries and Capital cities")
    public void getCountryAndCapitalCity() {
        List<WebElement> elements = driver.findElements(By.xpath("//div[@id='ct-list']//tr"));
        for (int i = 0; i < elements.size(); i++) {
            System.out.print(elements.get(i).getText());
            System.out.println();

        }
    }

    @AfterMethod
    public void quitBrowser() {
        driver.quit();
    }


}
