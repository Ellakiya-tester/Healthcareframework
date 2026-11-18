package stepdef;

import basic.Foundation;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import screens.BookScreen;

public class BookSteps extends Foundation {

	BookScreen book;
	
	@When("user click view slot")
	public void user_click_view_slot() {
		book = new BookScreen(driver);
		book.clickviewslot();
	}
	
	@When("user pick a date")
	public void user_pick_a_date() {
	   book.clickpickadate();
	}
	
	@When("user pick a time")
	public void user_pick_a_time() {
		book.clickpicktime();
	}
	
	@When("user click book this slot")
	public void user_click_book_this_slot() {
	    book.clickbookthisslot();
	}
	
	@When("user select appointment for myself")
	public void user_select_appointment_for_myself() {
	    book.clickwhoseappointment();
	}
	
	@When("user enter patient name {string}")
	public void user_enter_patient_name(String string) {
	    book.enterpatientname(string);
	}
	
	@When("user enter age {string}")
	public void user_enter_age(String string) {
	    book.enterage(string);
	}
	
	@When("user select gender {string}")
	public void user_select_gender(String string) {
	   book.selectgenderoption(string);
	}
	
	@When("user enter mobile number {string}")
	public void user_enter_mobile_number(String string) {
	    book.entermobilenumber(string);
	}
	
	@When("user enter email {string}")
	public void user_enter_email(String string) {
	    book.enteremail(string);
	}
	
	@When("user select visit type {string}")
	public void user_select_visit_type(String string) {
	    book.selectvisittype(string);
	}
	
	@When("user enter reason {string}")
	public void user_enter_reason(String string) {
	    book.enterreason(string);
	}
	
	@When("user select payment at the hospital")
	public void user_select_payment_at_the_hospital() {
	    book.clickpayment();
	}
	
	@When("user confirm details are correct")
	public void user_confirm_details_are_correct() {
	    book.clickcorrectdetails();
	}
	
	@When("user click confirm appointment")
	public void user_click_confirm_appointment() {
	    book.clickconfrimappointment();
	}

	@When("user open my appointments")
	public void user_open_my_appointments() {
		book.openmyappointments();
	}

	@Then("appointment for patient {string} should be displayed")
	public void appointment_for_patient_should_be_displayed(String text) {
		org.testng.Assert.assertTrue(book.istextdisplayed(text));
	}
	
}
