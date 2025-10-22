package lti;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

public class brokenlinks {
    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        driver.get("file:///C:/Users/Amaan/Downloads/brokenlinks.html");
        driver.manage().window().maximize();
        List<WebElement> alist = driver.findElements(By.tagName("a"));

        for (WebElement aElement : alist) {
            String url = aElement.getDomAttribute("href");
            checkBrokenLink(url);
        }

    }

    private static void checkBrokenLink(String url) throws IOException {
        //Checking if the url is broken or NOT!!
        //API Request for Java
        try {
            URL urlLink = new URL(url);
            HttpURLConnection connection = (HttpURLConnection) urlLink.openConnection();
            connection.setRequestMethod("HEAD");
            connection.connect(); //establish the connection
            int statusCode = connection.getResponseCode();

            if (statusCode >= 400) {
                System.out.println("Broken Link: " + url);
            } else if (statusCode >= 200 && statusCode < 400) {
                System.out.println("Valid link: " + url);
            }
        } catch (Exception e) {
            System.out.println("Caught the Exception " + e.getMessage());
        }

    }
}
