package Utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WebDriverConfiguration {


    private WebDriver driver;
    public String browser = PropertyFileReader.getInstance().getProperty("config", "browser");
    private static WebDriverConfiguration webDriverconfig;

    //Singleton Design pattern Implementation
    public static WebDriverConfiguration getInstance() {
        if (webDriverconfig == null) {
            webDriverconfig = new WebDriverConfiguration();
            return webDriverconfig;
        }
        return webDriverconfig;
    }

    public void openBrowser() {
        switch (browser.toLowerCase()) {

            case "chrome":
                driver = new ChromeDriver();
                break;
            case "edge":
                driver = new EdgeDriver();
                break;
            case "firefox":
                driver = new FirefoxDriver();
                break;
            default:
                System.out.println("Browser not supported" + browser);
                return;
        }

        driver.manage().window().maximize();
    }

    public void navigateToURL() {
        driver.get(PropertyFileReader.getInstance().getProperty("config", "app_url"));
    }

    public WebDriver getDriver() {
        return driver;
    }

    public void closeBrowser() {
        driver.quit();
    }
}
