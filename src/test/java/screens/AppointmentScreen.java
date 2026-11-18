package screens;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AppointmentScreen {

	private WebDriverWait wait;
	
	public AppointmentScreen(WebDriver driver) {
		this.wait= new WebDriverWait(driver, Duration.ofSeconds(30));
		
}
	
	By myappointments = By.id("nav-appointments");
	
	By search= By.id("appt-search");
	
	By filter= By.id("appt-filter");
	
	By cancelappointment= By.xpath("//button[normalize-space()='Cancel appointment']");
	
	By reschedule= By.xpath("//a[normalize-space()='Reschedule']");
	
	public void clickmyappointments() {
		wait.until(ExpectedConditions.elementToBeClickable(myappointments)).click();

	}
	
	public void searchappointments(String text) {
		WebElement box= wait.until(ExpectedConditions.visibilityOfElementLocated(search));
		box.clear();
		box.sendKeys(text);
	}
	
	public void selectfilter(String text) {
		new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(filter))).selectByVisibleText(text);
	
	}
	
	public void clickcancelappointment() {
		wait.until(ExpectedConditions.elementToBeClickable(cancelappointment)).click();
	}
	
	public void clickreschedule() {
		wait.until(ExpectedConditions.elementToBeClickable(reschedule)).click();
	}
	
	public boolean isappointmentdisplayed(String text) {
		By card = By.xpath("//*[normalize-space()='" + text + "']");
		try {
			return wait.until(ExpectedConditions.visibilityOfElementLocated(card)).isDisplayed();
		} 
		catch (TimeoutException e) {
			return false;
		}
	}}

