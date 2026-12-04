package Login;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Utility.FileUtility;



public class LoginToApplication_Test {
@Test
public void login_test() throws IOException {
//	FileUtility fuil=new FileUtility();
//	String Browser = fuil.readDataFromPropertiesFile("browser");
//	String url=fuil.readDataFromPropertiesFile("url");
//	String un=fuil.readDataFromPropertiesFile("username");
//	String pwd=fuil.readDataFromPropertiesFile("password");
//	
String	Browser=System.getProperty("browser");
String Url=System.getProperty("url");
String un=System.getProperty("un");
String pwd=System.getProperty("pwd");
System.out.println(Browser);
System.out.println(Url);
System.out.println(un);
System.out.println(pwd);
	WebDriver driver=null;
	if(Browser.equalsIgnoreCase("chrome")) {
		driver=new ChromeDriver();
	}
	System.out.println(Browser);
	driver.get(Url);
driver.findElement(By.name("user_name")).sendKeys(un);
driver.findElement(By.name("user_password")).sendKeys(pwd);
driver.findElement(By.id("submitButton")).click();
driver.quit();
}
}
