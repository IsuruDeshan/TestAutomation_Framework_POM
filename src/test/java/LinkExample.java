import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LinkExample {
    public WebDriver driver;

    @BeforeMethod
    public void openLinkTestPage() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://leafground.com/link.xhtml");

    }

    @Test
    public void LinkTests() {
        //Take to the Dashboard
        WebElement homelink = driver.findElement(By.linkText("Go to Dashboard"));
        homelink.click();
        driver.navigate().back();


        //Find My destination
        WebElement findTheUrlLink = driver.findElement(By.partialLinkText("Find the URL"));
        String path = findTheUrlLink.getAttribute("href");
        System.out.println("This link is going to : "+path);
//        findTheUrlLink.click();

        WebElement brokenLink  = driver.findElement(By.linkText("Broken?"));

        brokenLink.click();
        String title = driver.getTitle();
        if(title.contains("404")){
            System.out.println("The link is broken");
        }
        else {
            System.out.println("Not broken");
        }
        driver.navigate().back();



    }
    @AfterMethod
    public void closeBrowser(){
        driver.quit();
    }

}
