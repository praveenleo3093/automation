package selenium.pagetestcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.testng.annotations.Test;

import com.google.common.base.Function;

import selenium.pageobject.LoginPageObjects;

public class LoginTestCasesTest {

  @Test
  public void LoginTestCaseTest() {
	  WebDriver driver =  new ChromeDriver();
	  try {
			driver.get("https://www.saucedemo.com/");
			PageFactory.initElements(driver, LoginPageObjects.class);
			LoginPageObjects.username.sendKeys("standard_user");
			LoginPageObjects.password.sendKeys("secret_sauce");
			
			Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
					.withTimeout(Duration.ofSeconds(20)).pollingEvery(Duration.ofSeconds(5))
					.ignoring(NoSuchElementException.class)
					.withMessage("No Element is found after waiting for 20 seconds ");
		
			WebElement loginButtonElement = wait.until(new Function<WebDriver , WebElement>() {
				public WebElement apply(WebDriver driver) {
					 //WebElement element = driver.findElement(By.xpath("//*[@id=\"login-button\"]"));
					 WebElement element = LoginPageObjects.submit;
					return element;
				}
				});
			
			loginButtonElement.click();
			//LoginPageObjects.submit.click();
	} catch (Exception exception) {
		exception.printStackTrace();
	}finally {
		driver.close();
	}
	  
		
    
  }
}
