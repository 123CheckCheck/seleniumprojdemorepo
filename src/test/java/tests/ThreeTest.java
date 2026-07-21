package tests;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import resources.Base;

public class ThreeTest extends Base {
	
	public WebDriver driver;
	
	@Test
	public void testThree() throws IOException {
		
		System.out.println("Test3");
		
		driver = initializeDriver();
		
		driver.get("https://tutorialsninja.com/demo/");
		
		Assert.assertTrue(false);
		
		
	}
	
	@AfterMethod
	public void close(){
		driver.quit();
	}
}
