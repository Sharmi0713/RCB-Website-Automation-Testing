package utils;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Base {

    public static WebDriver driver;
    public static Properties prop;

    public void openBrowser() throws Exception {

        prop = new Properties();

        FileInputStream fis =
                new FileInputStream("config.properties");

        prop.load(fis);

        System.setProperty(
                "webdriver.chrome.driver",
                "./drivers/chromedriver.exe");

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
              .implicitlyWait(Duration.ofSeconds(10));

        driver.get(prop.getProperty("url"));
    }

    public void closeBrowser() {

        if(driver != null) {
            driver.quit();
        }
    }
}