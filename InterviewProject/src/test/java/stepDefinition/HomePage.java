package stepDefinition;

import org.testng.Assert;

import base.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pageObjects.HomePagePOM;

public class HomePage extends Base {
	
	HomePagePOM homePage;
	public HomePage() {
		homePage=new HomePagePOM(driver);
	}
	
	@Given("User Clicks on Label Employee on Jala Academy home page")
	public void user_Clicks_On_Label_Employee_on_Jala_Academy_home_page() {
		homePage.selectEmployee();
	}
	@Given("User verifies and clicks on create new employee option")
	public void user_Verifies_And_Clicks_On_Create_New_Employee_Option() {
		Assert.assertTrue(homePage.createNewEmployee(),"Create Option is not displayed");
		homePage.createNewEmployeeClick();
	}
	
	@When("User enters {string} as first name")
	public void user_enters_as_first_name(String firstName) {
	   homePage.enterFirstName(firstName);
	}

	@When("User enters {string} as last name")
	public void user_enters_as_last_name(String lastName) {
		 homePage.enterLastName(lastName);
	}

	@When("User enters {string} as email ID")
	public void enters_as_email_id(String email) {
		 homePage.enterEmail(email);

	}
	@When("User enters {string} as mobile Number")
	public void enters_as_mobile_Number(String Mobile) {
		 homePage.enterMobileNumber(Mobile);

	}
	@When("User enters {string} as DateOfBirth")
	public void user_enters_as_date_of_birth(String string) {
	   homePage.enterDOB(string);
	}

	@When("user select gender as male")
	public void user_select_gender_as_male() {
	   homePage.selectMale();
	}

	@When("user enter address as {string}")
	public void user_enter_address_as(String string) {
	   homePage.enterAddress(string);
	}

	@When("user selects country")
	public void user_selects_country() {
		homePage.selectCountry();
	}

	@When("user selects city")
	public void user_selects_city() {
		homePage.selectCity();
	}

	@When("user selects Skill as Automation QA")
	public void user_selects_skill_as_automation_qa() {
	   homePage.selectSkill();
	}

	@When("user clicks on Save Button on Create New Employee Page")
	public void user_clicks_on_save_button_on_create_new_employee_page() {
	   homePage.clickSave();
	}




	

}
