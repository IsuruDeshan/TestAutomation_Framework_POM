package Base;

import Utility.PropertyFileReader;
import Utility.WebDriverConfiguration;
import com.aventstack.chaintest.service.ChainPluginService;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class BaseClass {
//Tetsing Purpose adding this comment from Test Automation Framework project
    private static final Logger logger = LogManager.getLogger(BaseClass.class);
    public WebDriver driver;
    public String browser = PropertyFileReader.getInstance().getProperty("config", "browser");

    @BeforeSuite
    public void beforeSuite() {

        ChainPluginService.getInstance().addSystemInfo("Tester", System.getProperty("user.name"));
        ChainPluginService.getInstance().addSystemInfo("browser", browser);

        try {
            String screenShotFolderPath = System.getProperty("user.dir") + "/test-output/chaintest/resources";
            FileUtils.cleanDirectory(new File(screenShotFolderPath));
            logger.info("ScreenShot folder cleaned :test-output/chaintest");

        } catch (IOException e) {
            throw new RuntimeException(e);

        }

        try {
            String logFilePath = "logs/automation.log";
            File logFile = new File(logFilePath);
            if (logFile.exists()) {
                //clear the content of the file(truncate)
                FileUtils.write(logFile, "", false);

            } else {
                //Create the Log file if doesn't exist
                FileUtils.touch(logFile);
                logger.info("Log file created hence not exist :" + logFilePath);

            }

        } catch (IOException e) {
            logger.info("Error Cleaning or creating the log file :" + e.getMessage());
        }
    }


    @BeforeMethod
    public void setUp() {
        WebDriverConfiguration.getInstance().openBrowser();
        WebDriverConfiguration.getInstance().navigateToURL();
        logger.info("Test case automating with : " + browser);

        driver = WebDriverConfiguration.getInstance().getDriver();
        String implicit_wait = PropertyFileReader.getInstance().getProperty("config", "implicit_wait");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(implicit_wait)));
        WebDriverConfiguration.getInstance().navigateToURL();
    }


    @AfterMethod
    public void closeBrowser() {
        driver.quit();
    }

    public byte[] takeScreenshot() {
        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
        byte[] screenshot = takesScreenshot.getScreenshotAs(OutputType.BYTES);
        return screenshot;
    }

}
