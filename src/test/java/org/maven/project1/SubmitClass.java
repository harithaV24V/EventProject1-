package org.maven.project1;

import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class SubmitClass extends BaseClass{
	@Test(priority=1)
	@Parameters({ "browser", "Email", "password", })
	public void Execution(String browser, String mail, String pass) throws InterruptedException {
		
		//Browser Launch
	    setUp(browser);
				
		//URL launch:
		urlLaunch("https://www.eventplanner.net/");
		System.out.println(driver.getTitle());
		Assert.assertEquals(driver.getTitle(),"eventplanner.net: Find the Best Event Venues and Suppliers","Homepage title mismatch");
				
		//Handle Cookies
		waitForClickable(path("(//button[@type='button'])[2]"), 10).click();
		
		//Click Login
//		
		WebElement loginclk = waitForClickable(By.xpath("//a[text()='Login']"),10);
		Assert.assertTrue(loginclk.isDisplayed(), "Login button not visible");
	    waitForClickable(By.xpath("//a[text()='Login']"), 10).click();
	    
		//Send data
		LoginPage lp = new LoginPage();
	    waitForClickable(lp.getEmail1(), 10).sendKeys(mail);
		Thread.sleep(2000);
		waitForClickable(lp.getPass(), 10).sendKeys(pass);
		Thread.sleep(2000);
		
		//Login Button click
		WebElement loginSubmit=waitForClickable(By.xpath("//button[@type='submit']"), 10);
		Assert.assertTrue(loginSubmit.isDisplayed(), "login button not visible");
		loginSubmit.click();
		Thread.sleep(5000);
		
		// if it's an alert or any pop-up message
		try {
			driver.switchTo().alert().dismiss(); 
		} catch (NoAlertPresentException e) {
			waitForClickable(path("(//button[@type='button'])[4]"), 10).click(); 
		}
		
	}
	   
	
	@Test(priority=2,dataProvider = "search")
	public void Execution1(String search,String personcnt,String eventType,String EvntName,String message) throws InterruptedException {
		EventPage ep=new EventPage();
		ep.getSearch().click();
		

		//Send values in Search bar
		ep.getSend().sendKeys(search);
		Thread.sleep(1000);
		ep.getSearch1().click();
		Thread.sleep(1000);
		
		//Click Request offer and  form filling
		RequestPage rq=new RequestPage();
		waitForClickable(rq.getRequest(), 10).click();
//		waitForClickable(rq.getCreatenew(), 5).click();
		JsexecutorScrollup(rq.getEventDate());
		waitForClickable(rq.getEventDate(), 5).click();
		waitForClickable(rq.getDatePicker(), 5).click();
		rq.getPersonCnt().sendKeys(personcnt);
		waitForClickable(rq.getPersonCnt(), 5).click();
		dropDown(rq.getEventType(), eventType);
		rq.getEventName().sendKeys(EvntName);
		rq.getMessage().sendKeys(message);
		waitForClickable(rq.getSubmit(), 10)  .click();
		Thread.sleep(3000);
	}
	 
	
	
	@DataProvider(name = "search")
	private Object[][] data() {

//		Object dataa[][] ={{"Event Venue","250","business event","The Corporate Collective", "kindly accept the event request."},
//				{"Party","100","private party","Fun sparkle&shine","kindly accept the event request."},
//				{"meeting","50","team building","Collective creativity","kindly accept the event request."}};
		Object dataa[][] ={{"Event Venue","250","business event","The Corporate Collective", "kindly accept the event request."}};
		return dataa;

	}

	@AfterTest
	public void quitt() {
//		driver.quit();
	}


}
