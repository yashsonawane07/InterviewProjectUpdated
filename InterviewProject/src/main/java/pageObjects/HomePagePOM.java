package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class HomePagePOM {
	@FindBy(xpath = "//ul[@id='MenusDashboard']//a[normalize-space(.)='Employee']")
	private WebElement lblEmployee;
	@FindBy(xpath = "//ul[@id='MenusDashboard']//a[normalize-space(.)='Employee']/..//a[contains(text(),\" Create \")]")
	private WebElement lblCreateNewEmployee;
	@FindBy(xpath = "//label[contains(text(),\"First Name\")]/..//input")
	private WebElement inputFirstName;
	@FindBy(xpath = "//label[contains(text(),\"Last Name\")]/..//input")
	private WebElement inputLastName;
	@FindBy(xpath = "//label[contains(text(),\"Email\")]/..//input")
	private WebElement inputEmail;
	@FindBy(xpath = "//label[contains(text(),\"Mobile\")]/..//input")
	private WebElement inputMobile;
	@FindBy(xpath = "//label[contains(text(),\"Date\")]/..//input")
	private WebElement inputDate;
	@FindBy(xpath = "//input[@id=\"rdbMale\"]")
	private WebElement radioMale;
	@FindBy(xpath = "//div[@class=\"col-md-12 form-group\"]/label/../textarea")
	private WebElement inputAddress;
	@FindBy(xpath = "//select[@id=\"CountryId\"]")
	private WebElement selectCountry;
	@FindBy(xpath = "//select[@id=\"CityId\"]")
	private WebElement selectCity;
	@FindBy(xpath = "//input[@id=\"chkSkill_1\"]")
	private WebElement checkboxAutomation;
	@FindBy(xpath = "//button[@type=\"button\" and contains(text(),\"Save\")]")
	private WebElement btnSave;

	public HomePagePOM(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public void selectEmployee() {
		lblEmployee.click();
	}

	public Boolean createNewEmployee() {
		Boolean status = true;
		if (lblCreateNewEmployee.isDisplayed()) {
			status = true;
		} else {
			status = false;
		}

		lblCreateNewEmployee.click();
		return status;
	}

	public void createNewEmployeeClick() {
		lblCreateNewEmployee.click();
	}
	public void enterFirstName(String firstName) {
		inputFirstName.sendKeys(firstName);
	}
	public void enterLastName(String lastName) {
		inputLastName.sendKeys(lastName);
	}
	public void enterEmail(String email) {
		inputEmail.sendKeys(email);
	}
	public void enterMobileNumber(String mobileNumber) {
		inputMobile.sendKeys(mobileNumber);
	}
	public void enterDOB(String inputDate) {
		inputMobile.sendKeys(inputDate);
	}
	public void selectMale() {
		radioMale.click();
	}
	public void enterAddress(String address) {
		inputAddress.sendKeys(address);
	}
	public void selectCountry() {
		Select s=new Select(selectCountry);
		s.selectByVisibleText("India");
	}
	public void selectCity() {
		Select s=new Select(selectCity);
		s.selectByVisibleText("Pune");
	}
	
	public void selectSkill() {
		checkboxAutomation.click();
	}
	
	public void clickSave() {
		btnSave.click();
	}

}
