package stepdef;

import basic.Foundation;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import screens.Homescreen;


public class Homesteps extends Foundation {


	 Homescreen home;
	 
	 @Given("user is on Medicare home screen")
	 public void user_is_on_medicare_home_screen() {
	     introapp();
	     home = new Homescreen(driver);
	  
	}
	@When("user click home menu")
	public void user_click_home_menu() {
	    home.clickhomeMenu();
	  
	}
	@When("user select speciality {string}")
	public void user_select_speciality(String speciality) {
		home.selectspeciality(speciality);
	  
	}
	@When("user select branch {string}")
	public void user_select_branch(String branch) {
	 home.selectbranch(branch);
	    
	}
	@When("user click button {string}")
	public void user_click_button(String branch) {
	 home.clickbuttonname();
	  
	}
	
	@After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
	}
}
