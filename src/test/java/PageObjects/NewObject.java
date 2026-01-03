package PageObjects;
import io.github.bonigarcia.wdm.WebDriverManager;
import objects.landingPage;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

public class NewObject {
    public WebDriver driver;
    public landingPage lp;
    public WebDriver initialiseDriver() throws IOException {
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream(
                "D:/Workspace2/ScratchFramework/src/main/java/resources/GlobalData.properties"
        );
        prop.load(fis);
        String browserName = System.getProperty("browser")!=null? System.getProperty("browser"):prop.getProperty("browser");
        //prop.getProperty("browser");

        if(browserName.equalsIgnoreCase("chrome")){
            ChromeOptions options=new ChromeOptions();
            WebDriverManager.chromedriver().setup();
            if(browserName.contains("headless")) {
                options.addArguments("headless");
            }
            driver=new ChromeDriver(options);
            driver.manage().window().setSize(new Dimension(1440,900));

        } else if (browserName.equalsIgnoreCase("firefox")){
            driver = new FirefoxDriver();


        } else if (browserName.equalsIgnoreCase("edge")){
            driver = new EdgeDriver();

        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        return driver;
    }
    public List<HashMap<String,String>> getJsonDatatoMap(String filePath) throws IOException {
        //reading JSON to string
        String jsonContent= FileUtils.readFileToString(new File(filePath));

        //Convert String to Hashmap
        ObjectMapper mapper = new ObjectMapper();
        List<HashMap<String,String>> data=mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>() {
        });
        //{map,map}
        return data;


    }
    @BeforeMethod(alwaysRun = true)
    public landingPage launchBrowser() throws IOException {
        driver=initialiseDriver();

        lp = new landingPage(driver);
        lp.goTo();
        return lp;
    }
    @AfterMethod(alwaysRun = true)
    public void tearDown(){
        driver.close();
    }
    public String getScreenshot(String methodName, WebDriver driver) throws IOException {

        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);

        String destinationPath =
                System.getProperty("user.dir") +
                        "/reports/" +
                        methodName +
                        ".png";

        File destination = new File(destinationPath);
        FileUtils.copyFile(source, destination);

        return destinationPath;
    }

}

