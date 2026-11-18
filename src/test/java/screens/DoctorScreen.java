package screens;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DoctorScreen {

	private WebDriverWait wait;
	
	public DoctorScreen(WebDriver driver) {
		this.wait= new WebDriverWait(driver, Duration.ofSeconds(30));
		
}
	By findadoctor=By.id("nav-doctors");
	
	By sortby = By.id("sort-by");
	
	By filtersspeciality=By.id("filter-speciality");

	By fee=By.id("fee-max");
	
	By ratings = By.xpath("//label[contains(.,'4.5 and above')]");
	
	By buttonname=By.id("clear-filters");
	

	public void clickfindadoctor() {
		 wait.until(ExpectedConditions.elementToBeClickable(findadoctor)).click();
	}
	
	public void selectsortby(String text) {
		new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(sortby))).selectByVisibleText(text);
	}
	
	public void selectfiltersspeciality(String text) {
		new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(filtersspeciality))).selectByVisibleText(text);
	}
	
	public void clickbranchname(String text) {
		By branchname = By.xpath("//label[@class='check'][contains(.,'" + text + "')]");
		wait.until(ExpectedConditions.elementToBeClickable(branchname)).click();
	}
	
	public void setfee(int times) {
		WebElement slider = wait.until(ExpectedConditions.visibilityOfElementLocated(fee));
		for (int i = 0; i < times; i++) {
			slider.sendKeys(Keys.ARROW_LEFT);
		}
	}
	
	public void clickyearsofexperience(String text) {
		By yearsofexperience = By.xpath("//label[@class='radio'][contains(.,'" + text + "')]");
		wait.until(ExpectedConditions.elementToBeClickable(yearsofexperience)).click();
	}
	
	public void clickratings() {
		wait.until(ExpectedConditions.elementToBeClickable(ratings)).click();
	}
	
	public void clickbuttonname() {
		wait.until(ExpectedConditions.elementToBeClickable(buttonname)).click();
	}
}
	
