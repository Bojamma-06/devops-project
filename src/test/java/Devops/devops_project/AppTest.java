package Devops.devops_project;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest {

    @Test
    public void verifyHomePageHeading() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        WebDriver driver = new ChromeDriver(options);
        try {
            driver.get("http://localhost:8085/devops-project/");
            String text = driver.findElement(By.id("heading")).getText();
            assertEquals("Welcome to DevOps CI/CD Pipeline", text);
        } finally {
            driver.quit();
        }
    }
}