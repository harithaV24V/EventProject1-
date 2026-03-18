package org.maven.project1;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ContrastChange extends BaseClass{

	@Test
    @Parameters("browser")
	public void Contrast(String browser) throws InterruptedException {
	//Browser Launch
    setUp(browser);
			
	//URL launch:
	urlLaunch("https://www.eventplanner.net/");
	System.out.println(driver.getTitle());
	Assert.assertEquals(driver.getTitle(),"eventplanner.net: Find the Best Event Venues and Suppliers","Homepage title mismatch");
			
	//Handle Cookies
	waitForClickable(path("(//button[@type='button'])[3]"), 10).click();
	HomePage hp=new HomePage();
	
	waitForClickable(hp.getChangeColor(), 10).click();
	Thread.sleep(2000);
	waitForClickable(hp.getContrast(), 10).click();
;	Thread.sleep(2000);
    hp.getUpdate().click();
    Thread.sleep(2000);
    driver.navigate().back();
    waitForVisibility(hp.getLanguage(), 10).click();
    Thread.sleep(2000);
    waitForClickable(hp.getFindLanguage(), 10).click();
	}
	
	
	@AfterClass
	public void quit() {
//		driver.quit();
	}
	}
