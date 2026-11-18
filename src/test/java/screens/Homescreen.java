package screens;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Homescreen {

	private WebDriverWait wait;
	
	public Homescreen(WebDriver driver) {
		this.wait= new WebDriverWait(driver, Duration.ofSeconds(30));
		
	}
	
	By homeMenu= By.xpath("//a[@id='nav-index']") ;
	 
	By speciality=By.xpath("//select[@id='quick-speciality']");
	
	By branch= By.id("quick-branch");
	
	By buttonname=By.xpath("//button[text()='Find doctors']");
	
	
	public void clickhomeMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(homeMenu)).click();
    }
	
	public void selectspeciality(String text) {
		new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(speciality))).selectByVisibleText(text);
	}
	
	public void selectbranch(String text) {
		new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(branch))).selectByVisibleText(text);
	}
	
	public void clickbuttonname() {
        wait.until(ExpectedConditions.elementToBeClickable(buttonname)).click();
    }
	
	
	}

