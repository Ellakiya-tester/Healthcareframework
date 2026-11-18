package screens;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LabreportScreen {

	public WebDriverWait wait;
	
	
	public LabreportScreen(WebDriver driver) {
		this.wait= new WebDriverWait(driver,Duration.ofSeconds(30));
	}
	
	By labreports = By.id("nav-reports");
	
	By searchreport= By.id("report-search");
	
	By type= By.id("report-type");
	
	By status= By.id("report-status");
	
	public void clicklabreports() {
		wait.until(ExpectedConditions.elementToBeClickable(labreports)).click();
	}
	
	public void entersearchreport(String text) {
		WebElement box= wait.until(ExpectedConditions.visibilityOfElementLocated(searchreport));
		box.clear();
		box.sendKeys(text);
	}
	
	public void selecttype(String text) {
		new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(type))).selectByVisibleText(text);
	}

	public void selectstatus(String text) {
		new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(status))).selectByVisibleText(text);
	}
	
}
