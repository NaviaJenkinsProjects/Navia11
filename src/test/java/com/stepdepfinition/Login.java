package com.stepdepfinition;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.baseclass.BaseClass;

import atu.testrecorder.ATUTestRecorder;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;

public class Login extends BaseClass {
	
	public static ATUTestRecorder recorder;

	Actions ac = new Actions(driver);
	static Set<String> windowHandles = driver.getWindowHandles();
	static ArrayList<String> li = new ArrayList<String>(windowHandles);

	@Before
	public static void beforeStartTestCase() throws Exception {
		DateFormat dateFormat = new SimpleDateFormat("yy-MM-dd HH-mm-ss");
		Date date = new Date();
		recorder = new ATUTestRecorder(
				"D:\\Projects\\Navia_11\\Video",
				"RecordedVideo-" + dateFormat.format(date), false);
		recorder.start();


	}

	@After
	public static void afterTestCase() throws Exception {

		recorder.stop();



		driver.manage().deleteAllCookies();

	
	}

	@Given("User Navigate to Navia11")
	public void user_navigate_to_navia11() throws InterruptedException, AWTException {
		Thread.sleep(2000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
		
		driver.get("https://web.navia.co.in/login.php");

		

		Thread.sleep(1000);

		try {
			
			WebDriverWait wait1 = new WebDriverWait(driver, java.time.Duration.ofSeconds(5));
			WebElement element2 = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'Login with client code')]")));
			JavascriptExecutor js = (JavascriptExecutor) driver;
		       js.executeScript("arguments[0].click();", element2);
			sleep(1000);
			
		} catch (Exception e) {
			
			WebDriverWait wait1 = new WebDriverWait(driver, java.time.Duration.ofSeconds(2));
			WebElement element2 = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[@id='login_fsmt1'])[2]")));
			
			JavascriptExecutor js = (JavascriptExecutor) driver;
		       js.executeScript("arguments[0].click();", element2);
			sleep(1000);
		}
		

		driver.findElement(By.xpath("//input[@name='clientCode']")).click();
		driver.findElement(By.xpath("//input[@name='clientCode']")).sendKeys("VIEW8");
		sleep(1000);
		
		driver.findElement(By.xpath("//input[@name='lPassword']")).click();
		driver.findElement(By.xpath("//input[@name='lPassword']")).sendKeys("Navia@123");
		sleep(1000);
		
//		driver.findElement(By.xpath("//input[@onclick='GetTOTP()']")).click();
//		sleep(1000);

		try {
			
			  WebDriverWait wait7 = new WebDriverWait(driver, java.time.Duration.ofSeconds(200));
		        WebElement otp = wait7.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'Agree')]//parent::button")));

				Thread.sleep(1000);
				
				if (otp.isDisplayed()) {
					
					otp.click();
					
				}
				
				else {
					
					System.out.println("Agree Button Not Display");
				}
			
		} catch (Exception e) {
			// TODO: handle exception
		}
      


		Thread.sleep(1000);
			
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
