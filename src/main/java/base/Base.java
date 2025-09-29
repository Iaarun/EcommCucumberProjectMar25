package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import utilities.ConfigReader;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

public class Base {
   public  static WebDriver driver;
   public static Properties prop;


//   public Base(){
//         prop = new Properties();
//         try {
//             FileInputStream input =new FileInputStream("src/test/resources/config/config.properties");
//              prop.load(input);
//         } catch (Exception e) {
//              e.printStackTrace();
//              throw new RuntimeException("Failed to load properties file");
//         }
//   }

    public static void initializeDriver(){
       String browser= ConfigReader.getProperty("browser");
   //     String browser = prop.getProperty("browser");
        if(driver==null){
            if (browser.equalsIgnoreCase("chrome")) {
                System.setProperty("webdriver.chrome.driver", "src/test/resources/driver/chromedriver.exe");
                driver = new ChromeDriver();
            }else{
                throw new IllegalArgumentException("Browser not supported: " + browser);
            }
        }
         driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

        driver.get(ConfigReader.getProperty("app.url"));

    }
}
