package org.maven.project1;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EventPage extends BaseClass{
	public EventPage() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name = "q")
	private WebElement sendvalue;

	public WebElement getSendValue() {
		return sendvalue;
	}

	@FindBy(xpath = "(//button[@type='submit'])[1]")
	private WebElement search;

	public WebElement getSearch() {
		return search;
	}

	@FindBy(xpath = "(//input[@type='text'])[3]")
	private WebElement send;

	public WebElement getSend() {
		return send;
	}

	@FindBy(xpath = "(//button[@type='submit'])[1]")
	private WebElement search1;

	public WebElement getSearch1() {
		return search1;
	}
}
