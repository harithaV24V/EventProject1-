package org.maven.project1;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RequestPage  extends BaseClass{
    public RequestPage() {
    	PageFactory.initElements(driver, this);
    }

 @FindBy(xpath="(//a[text()='Request offer'])[2]")
 private WebElement request;
 public WebElement getRequest() {
	   return request;
 }
 @FindBy(xpath="//label[text()='Date of the event']")
 private WebElement getdateforscroll;
 public WebElement getForScroll() {
	   return getdateforscroll;
 }
 @FindBy(id="m_EventDate")
 private WebElement eventdate;
 public WebElement getEventDate() {
	   return eventdate;
 }
 @FindBy(xpath="//div[text()='16']")
 private WebElement datepicker;
 public WebElement getDatePicker() {
	   return datepicker;
 }
 @FindBy(id="m_PersonCount")
 private WebElement personcount;
 public WebElement getPersonCnt() {
	   return personcount;
 }
 @FindBy(id="m_EventType")
 private WebElement eventType;
 public WebElement getEventType() {
	   return eventType;
	   
 }
 @FindBy(name="eo_Title")
 private WebElement eventName;
 public WebElement getEventName() {
	   return eventName;
 }
 @FindBy(name="eo_Text")
 private WebElement message;
 public WebElement getMessage() {
      return message;
 }
 @FindBy(xpath="(//button[@type='submit'])[4]")
 private WebElement submit;
 public WebElement getSubmit() {
	   return submit;
 }
 @FindBy(xpath="//strong[text()='Create a new event']")
 private WebElement create;
 public WebElement getCreatenew() {
	   return create;
 }

}
