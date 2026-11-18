package stepdef;

import basic.Foundation;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import screens.LabreportScreen;

public class LabreportSteps extends Foundation {

	LabreportScreen lab;

	@Given("user is on Lab reports screen")
	public void user_is_on_lab_reports_screen() {
		introapp();
		lab = new LabreportScreen(driver);
		lab.clicklabreports();
	}

	@When("user search report {string}")
	public void user_search_report(String text) {
		lab.entersearchreport(text);
	}

	@When("user select report type {string}")
	public void user_select_report_type(String text) {
		lab.selecttype(text);
	}

	@When("user select status {string}")
	public void user_select_status(String text) {
		lab.selectstatus(text);
	}
}