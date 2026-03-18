package org.maven.project1;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	static WebDriver driver;

	public void setUp(String browser) {
		//	public void setUp() {
		if (browser.equalsIgnoreCase("edge")) {
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
		} else if (browser.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("firefox")) {
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();

		} else {
			System.out.println("Browser not Supported");
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		//		WebDriverManager.edgedriver().setup();
		//		driver =new EdgeDriver();
	}
	public static void urlLaunch(String a) {
		driver.get(a);
	}
	public static WebElement path(String c) {
		WebElement path = driver.findElement(By.xpath(c));
		return path;
	}

	public static void Jsexecutor(String b) {
		WebElement path = driver.findElement(By.xpath(b));
		JavascriptExecutor ref = (JavascriptExecutor) driver;
		ref.executeScript("arguments[0].click();", path);

	}
	public static void JsexecutorScrollup(WebElement element) {
//		WebElement path = driver.findElement(By.xpath(b));
		JavascriptExecutor ref = (JavascriptExecutor) driver;
		ref.executeScript("arguments[0].scrollIntoView(true);",element);

	}
	public static void dropDown(WebElement element,String c) {
		Select s=new Select(element);
		s.selectByVisibleText(c);
		
	}
	public static void mouseAction(WebElement web) {
		Actions a = new Actions(driver);
		a.moveToElement(web).perform();

	}

	public static WebElement waitForVisibility(WebElement element, int seconds) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
		return wait.until(ExpectedConditions.visibilityOf(element));
	}

	public static WebElement waitForClickable(WebElement element, int seconds) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
		return wait.until(ExpectedConditions.elementToBeClickable(element));
	}

	public static WebElement waitForClickable(By element, int seconds) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
		return wait.until(ExpectedConditions.elementToBeClickable(element));
	
}
	public static void screenShot(String name) throws IOException {

		TakesScreenshot tk = (TakesScreenshot) driver;
		File src = tk.getScreenshotAs(OutputType.FILE);
		File dest = new File("C:\\Users\\harit\\eclipse-workspace\\EventProjecttt\\src\\test\\resources\\captures"
				+ name + ".jpg");
		
		FileUtils.copyFile(src, dest);
	}

}
