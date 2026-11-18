package screens;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BookScreen {

	private WebDriverWait wait;
	
	public BookScreen(WebDriver driver) {
		this.wait= new WebDriverWait(driver,Duration.ofSeconds(30));
	}
	
	By viewslot = By.xpath("//a[contains(@href,'id=D002')]");
	
	By pickadate= By.xpath("//button[@data-date='2026-11-17']");
	
	By picktime= By.xpath("//button[@data-time='09:00']");
	
	By bookthisslot=By.id("book-slot");
	
	By whoseappointment= By.xpath("//label[normalize-space()='Myself']");
	
	By patientname= By.id("patient-name");
	
	By age=By.id("patient-age");
	
	By mobilenumber=By.id("patient-mobile");
	
	By email=By.id("patient-email");
	
	By visittype=By.id("visit-type");
	
	By reason= By.xpath("//textarea[@placeholder='Describe the symptoms in at least 10 characters']");
	
	By payment=By.xpath("//label[@class='radio'][contains(normalize-space(),'Pay at the hospital')]");
	
	By correctdetails=By.xpath("//label[@class='check'][contains(normalize-space(),'I confirm the details are correct')]");
	
	By confrimappointment = By.id("confirm-appointment");
	
	By myappointments = By.id("nav-appointments");   
	
	
	public void clickviewslot() {
		wait.until(ExpectedConditions.elementToBeClickable(viewslot)).click();
	}
	
	public void clickpickadate() {
		wait.until(ExpectedConditions.elementToBeClickable(pickadate)).click();
	}

	public void clickpicktime() {
		wait.until(ExpectedConditions.elementToBeClickable(picktime)).click();
	}
	
	public void clickbookthisslot() {
		wait.until(ExpectedConditions.elementToBeClickable(bookthisslot)).click();
	}
	
	public void clickwhoseappointment() {
		wait.until(ExpectedConditions.elementToBeClickable(whoseappointment)).click();
	}
	
	public void enterpatientname(String text) {
		WebElement box = wait.until(ExpectedConditions.visibilityOfElementLocated(patientname));
		box.clear();
		box.sendKeys(text);
	}
	
	public void enterage(String text) {
		WebElement box = wait.until(ExpectedConditions.visibilityOfElementLocated(age));
		box.clear();
		box.sendKeys(text);
	}
	
	public void selectgenderoption(String text) {
		By genderoption = By.xpath("//label[normalize-space()='" + text + "']");
		wait.until(ExpectedConditions.elementToBeClickable(genderoption)).click();
	}
	
	public void entermobilenumber(String text) {
		WebElement box = wait.until(ExpectedConditions.visibilityOfElementLocated(mobilenumber));
		box.clear();
		box.sendKeys(text);
	}
	
	public void enteremail(String text) {
		WebElement box = wait.until(ExpectedConditions.visibilityOfElementLocated(email));
		box.clear();
		box.sendKeys(text);
	}
	
	public void selectvisittype(String text) {
		new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(visittype))).selectByVisibleText(text);
	}
	
	public void enterreason(String text) {
		WebElement box = wait.until(ExpectedConditions.visibilityOfElementLocated(reason));
		box.clear();
		box.sendKeys(text);
	}
	
	public void clickpayment() {
		wait.until(ExpectedConditions.elementToBeClickable(payment)).click();
	}
	
	public void clickcorrectdetails() {
		wait.until(ExpectedConditions.elementToBeClickable(correctdetails)).click();
	}
	
	public void clickconfrimappointment() {
		wait.until(ExpectedConditions.elementToBeClickable(confrimappointment)).click();
	}
	
	public void openmyappointments() {
		wait.until(ExpectedConditions.elementToBeClickable(myappointments)).click();
	}

	public boolean istextdisplayed(String text) {
		By locator = By.xpath("//main//*[contains(normalize-space(),'" + text + "')]");
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
			return true;
		} catch (org.openqa.selenium.TimeoutException e) {
			return false;
		}
	}
}
