package selenium.pageobject;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductPageObjects {
	
	@FindBy(xpath = "//div[text()=\"Sauce Labs Backpack\"]" )
	public static WebElement productname;
	
	@FindBy(xpath = "//*[@id=\"inventory_container\"]/div/div[1]/div[2]/div[2]/div")
	public static WebElement productvalue;

	@FindBy(xpath = "//div[@class='inventory_item_name ']")
	public static WebElement productlist;
	
}
