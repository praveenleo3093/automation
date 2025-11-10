package selenium.pageobject;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPageObjects {
	
	@FindBy(name = "user-name")
	public static WebElement username;
	
	@FindBy(name="password")
	public static WebElement password;
	
	@FindBy(xpath="//*[@id=\"login-button\"]")
	public static WebElement submit;
	
	
	/*
	 * public static WebElement username(WebDriver driver) { return
	 * driver.findElement(By.name("user-name")); }
	 * 
	 * public static WebElement password(WebDriver driver) { return
	 * driver.findElement(By.name("password")); }
	 * 
	 * public static WebElement submit(WebDriver driver) { return
	 * driver.findElement(By.xpath("//*[@id=\"login-button\"]")); }
	 */
	
}
