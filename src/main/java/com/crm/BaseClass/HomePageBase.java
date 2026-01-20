package com.crm.BaseClass;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.crm.FileUtility.ReadFile;
import com.crm.FileUtility.ReadFromProperties;
import com.crm.pom.Login;

public class HomePageBase {
	public static WebDriver driver=null;
@BeforeMethod
public void precondition() throws IOException {
	String browser=ReadFromProperties.propertiesFile("browser");
	String url=ReadFromProperties.propertiesFile("url");
	if(browser.equalsIgnoreCase("chrome")) {
	 driver=new ChromeDriver();
	 }
	else if (browser.equalsIgnoreCase("edge")) {
		driver=new EdgeDriver();
	}
	else if(browser.equalsIgnoreCase("firefox")) {
		driver=new FirefoxDriver();
	}
	else {
		driver=new ChromeDriver();
	}
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get(url);
}


public void login() throws IOException
{
	String username=ReadFromProperties.propertiesFile("username");
	String password=ReadFromProperties.propertiesFile("password");
	Login log=new Login(driver);
	log.username().sendKeys(username);	
	log.password().sendKeys(password);

}
@AfterMethod
public void postCondition() {
//	driver.quit();
}
}
