package stepdef;

import basic.Foundation;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import screens.DoctorScreen;

public class DoctorSteps extends Foundation {

	DoctorScreen doctor;
	
	@Given("user is on find a doctor page")
	public void user_is_on_find_a_doctor_page() {
		 introapp();
		 doctor = new DoctorScreen(driver);
		 doctor.clickfindadoctor();
	    
	}
	
	@When("user select sort by {string}")
	public void user_select_sort_by(String string) {
	    doctor.selectsortby(string);
	}
	
	@When("user select filter speciality {string}")
	public void user_select_filter_speciality(String string) {
	  doctor.selectfiltersspeciality(string);
	}
	
	@When("user select branch name {string}")
	public void user_select_branch_name(String string) {
	    doctor.clickbranchname(string);
	}
	
	@When("user move fee slider left {int} times")
	public void user_move_fee_slider_left_times(int times) {
	    doctor.setfee(times);
	}
	
	@When("user select experience {string}")
	public void user_select_experience(String string) {
	   doctor.clickyearsofexperience(string);
	}
	
	@When("user select rating {double} and above")
	public void user_select_rating_and_above(Double double1) {
	    doctor.clickratings();
	}
	
	@When("user click clear all filters")
	public void user_click_clear_all_filters() {
	    doctor.clickbuttonname();
	}
}
