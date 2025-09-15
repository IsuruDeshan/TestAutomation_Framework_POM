package Pages;

import Base.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterSuccessPage extends BaseClass {

    public RegisterSuccessPage(WebDriver driver) {
//        this.driver = driver;
        PageFactory.initElements(driver,this);
    }
    @FindBy(xpath = "//b[starts-with(text(),' Dear ')]")
    public WebElement successText;

    public String selectRegisterText() {

        return  successText.getText();

    }

}
