package Pages;

import Base.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class RegisterPage extends BaseClass {

    public RegisterPage(WebDriver driver){
        PageFactory.initElements(driver, this);
    }

//Elements
    @FindBy(xpath = "//input[@name='firstName']")
    public WebElement fname_ele;

    @FindBy(xpath = "//input[@name='lastName']")
    public WebElement lname_ele;

    @FindBy(xpath = "//input[@name='phone']")
    public WebElement phone_ele;

    @FindBy(xpath = "//input[@id='userName']")
    public WebElement uname_ele;
    @FindBy(xpath = "//input[@name='address1']")
    public WebElement address_ele;
    @FindBy(xpath = "//input[@name='city']")
    public WebElement city_ele;

    @FindBy(xpath = "//input[@name='state']")
    public WebElement state_ele;

    @FindBy(xpath = "//input[@name='postalCode']")
    public WebElement pcode_ele;

    @FindBy(xpath = "//select[@name='country']")
    public WebElement country_ele;

    @FindBy(xpath = "//input[@id='email']")
    public WebElement email_ele;

    @FindBy(xpath = "//input[@name='password']")
    public WebElement password_ele;

    @FindBy(xpath = "//input[@name='confirmPassword']")
    public WebElement confirmPass_ele;

    @FindBy(xpath = "//input[@name='submit']")
    public WebElement submitBtn;



//    Actions

    public void selectRegisterMenu() {
        email_ele.sendKeys();
    }

    public void setfirstName(String firstname) {
        fname_ele.sendKeys(firstname);
    }

    public void setlastName(String lastname) {
        lname_ele.sendKeys(lastname);
    }

    public void setphone(String phone) {
        phone_ele.sendKeys(phone);
    }

    public void setusername(String uname) {
        uname_ele.sendKeys(uname);
    }

    public void setaddress(String address) {
        address_ele.sendKeys(address);
    }

    public void setcity(String city) {
        city_ele.sendKeys(city);
    }

    public void setState(String state) {
        city_ele.sendKeys(state);
    }

    public void setpcode(String postcode) {
        pcode_ele.sendKeys(postcode);
    }

    public void selecttcountry(String country) {

        Select dropdwoncountry = new Select(country_ele);
        dropdwoncountry.selectByIndex(2);
    }

    public void setemail(String email) {
        email_ele.sendKeys(email);
    }

    public void setpassword(String password) {
        password_ele.sendKeys(password);
    }

    public void setconfirmPass(String cpassword) {
        confirmPass_ele.sendKeys(cpassword);
    }

    public void clickSubmitBtn() {
        submitBtn.click();
    }

}
