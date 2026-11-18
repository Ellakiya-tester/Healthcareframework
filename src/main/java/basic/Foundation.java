package basic;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;


public class Foundation {

	
	public static WebDriver driver;
	
	public void introapp() {
		
		WebDriverManager.chromedriver().setup();
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://jstestingacademy.co.in/qa-apps/medicare/index.html");
		
	}

	public void closeapp() {
		if(driver != null) {
			driver.quit();
		}
	}
}
