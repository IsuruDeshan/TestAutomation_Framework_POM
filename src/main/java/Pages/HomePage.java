package Pages;

import Base.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BaseClass {

    public HomePage(WebDriver driver){

        PageFactory.initElements(driver, this);
    }
    //Elements
 @FindBy (linkText = "REGISTER")
    public WebElement registerBtn_ele;


//Actions
    public void clickRegisterBtn(){
        registerBtn_ele.click();
        System.out.println("Test the GIT branching");
        System.out.println("Test the GIT branching");
    }
}
