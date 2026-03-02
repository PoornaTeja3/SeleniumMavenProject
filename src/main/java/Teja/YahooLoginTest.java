package Teja;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class YahooLoginTest {
	
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        
        // Step 1: Open Yahoo Login Page
        driver.get("https://login.yahoo.com/");
        
        // Step 2: Enter Email / Username
        WebElement username = driver.findElement(By.id("login-username"));
        username.sendKeys("poornatejak333@gmail.com");
        
        // Step 3: Click Next
        driver.findElement(By.id("login-signin")).click();
        Thread.sleep(2000);
        
        // Step 4: Enter Password
        WebElement password = driver.findElement(By.id("login-passwd"));
        password.sendKeys("PoornaTeja@333");
        
        // Step 5: Click Login
        driver.findElement(By.id("login-signin")).click();
        Thread.sleep(5000);
        
        // Step 6: Print Title (verification)
        System.out.println("Page Title After Login: " + driver.getTitle());
        driver.quit();
    }
}