package com.Utility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CommonUtility {
	private static WebDriver driver;
	
	public CommonUtility(WebDriver driver) {
		this.driver=driver;
	}
	public static void launchBrowser() {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\mohammed.irfan\\Documents\\WebApplication\\Web_Application_TestNG\\target\\Browsers\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		 driver = new ChromeDriver();
		driver.get("https://in.bookmyshow.com/explore/movies-chennai");
		driver.manage().window().maximize();
		}
	
	
		public WebElement getElement(WebElement element, int timeOut) {
			try {
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
				return wait.until(ExpectedConditions.visibilityOf(element));

			} catch (Exception e) {
				e.printStackTrace();
				return null;
			}
		}
	
		public String getText(WebElement element) {
			try {
				return element.getText();
			} catch (Exception e) {
				e.printStackTrace();
				return null;
			}
		}

		public void sendKeys(WebElement element , String input) {
			try {
				element.sendKeys(input);
			}catch(Exception e){
				e.printStackTrace();
			}
		}
		
		public void click(WebElement element) {
			try {
				element.click();
			}catch(Exception e){
				e.printStackTrace();
			}
		}
		public void clear(WebElement element) {
			try {
				element.clear();
			}catch(Exception e){
				e.printStackTrace();
			}
		}

		public static void main(String[] args) {
			launchBrowser();
		}
}
