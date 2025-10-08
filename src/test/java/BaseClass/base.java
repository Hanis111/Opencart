package BaseClass;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;// log4j2
import org.apache.logging.log4j.Logger;// log4j2
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class base {
	
public WebDriver driver;
public Logger logger;
public Properties pr;
	
//public base (WebDriver driver){
//	this.driver= driver;
//	}

@BeforeClass
public void setup() throws IOException {
	
	FileReader file = new FileReader("./src\\test\\resources\\config.properties");
	pr=new Properties();
	pr.load(file);
	
	logger = LogManager.getLogger(this.getClass());
	
	ChromeOptions options = new ChromeOptions();
	//options.addArguments("--headless=false");
	driver = new ChromeDriver(options);
	
	
	
	driver.manage().deleteAllCookies();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.get(pr.getProperty("URL"));
	driver.manage().window().maximize();	
}

@AfterClass
public void tearDown() {
	driver.quit();
}

}
