package testCases;

import Base.BaseClass;
import Pages.HomePage;
import Pages.RegisterPage;
import Pages.RegisterSuccessPage;
import Utility.PropertyFileReader;
import com.aventstack.chaintest.plugins.ChainTestListener;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC001_RegisterUserTest extends BaseClass {
    private static  final Logger logger = LogManager.getLogger(TC001_RegisterUserTest.class);
    String Pass = PropertyFileReader.getInstance().getProperty("testData","pass");

    @Test
    public void TC001() throws InterruptedException {
        logger.info("*** Starting TC001_RegisterUserTest ***");
        HomePage homePage = new HomePage(driver);
        homePage.clickRegisterBtn();
        RegisterPage registerpage = new RegisterPage(driver);
        ChainTestListener.embed(takeScreenshot(),"image/png");

        registerpage.setfirstName("Isuru");
        registerpage.setlastName("Jagoda");
        registerpage.setphone("121324234");
        registerpage.setemail("Jagoda@gmail.com");
        registerpage.setaddress("363/1/B, midella,thalawa");
        registerpage.setcity("Galle");
        registerpage.setState("southern");
        registerpage.setpcode("21");
        registerpage.selecttcountry("3");
        registerpage.setusername("Jagoda123");
        registerpage.setpassword(Pass);
        registerpage.setconfirmPass(Pass);
        registerpage.clickSubmitBtn();

        RegisterSuccessPage registerSuccessPage = new RegisterSuccessPage(driver);
        Assert.assertEquals(registerSuccessPage.selectRegisterText(),"Dear Isuru Jagoda,");
        logger.info("*** Ended TC001_RegisterUserTest * **");
        ChainTestListener.embed(takeScreenshot(),"image/png");
    }

}
