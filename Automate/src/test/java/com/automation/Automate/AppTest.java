package com.automation.Automate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.FileInputStream;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Unit test for simple App.
 */
public AppTest() {
	try {
		FileInputStream file = new FileInputStream("config.properties");
		properties.load(file);
		System.out.println(properties.get("browser"));
		System.out.println(properties.get("url"));
		System.out.println(properties.get("username"));
		System.out.println(properties.get("password"));
		initializeDriver();
	} catch (Exception exception) {
		exception.printStackTrace();
	}
	
}

private void initializeDriver() {
	try {
		if(properties.get("browser").equals("chrome")) {
			System.setProperty("webdriver.chrome.driver", "D:\\Maven\\chromedriver-win32\\chromedriver.exe");
			driver = new ChromeDriver();
		}
	} catch (Exception exception) {
		exception.printStackTrace();
	}
	
}
