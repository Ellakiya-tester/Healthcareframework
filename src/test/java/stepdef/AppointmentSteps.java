package stepdef;

import org.testng.Assert;

import basic.Foundation;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import screens.AppointmentScreen;

public class AppointmentSteps extends Foundation  {

	AppointmentScreen appointment;
	
	@Given("user is on appointments screen")
	public void user_is_on_appointments_screen() {
	    introapp();
	    appointment = new AppointmentScreen(driver);
	    appointment.clickmyappointments();
	}
	
	@When("user select appointment filter {string}")
	public void user_select_appointment_filter(String text) {
		appointment.selectfilter(text);
	}
	
	@When("user search appointment {string}")
	public void user_search_appointment(String string) {
		appointment.searchappointments(string);
	}
	
	@When("user click cancelappointment")
	public void user_click_cancelappointment() {
		appointment.clickcancelappointment();
	}
	
	@When("user click reschedule")
	public void user_click_reschedule() {
		appointment.clickreschedule();
	}
	
	@Then("appointment {string} should be displayed")
	public void appointment_should_be_displayed(String string) {
	    Assert.assertTrue(appointment.isappointmentdisplayed(string));
	}
}
