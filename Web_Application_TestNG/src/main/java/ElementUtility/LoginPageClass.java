package ElementUtility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Utility.CommonUtility;

public class LoginPageClass {

	private WebDriver driver;
	private CommonUtility util;
	
	public By signInBtn= By.xpath("//button[@aria-label='Sign in']");
	public By phoneNumber =By.id("userMobileNumber");
	public By continueBTN= By.xpath("//*[@aria-label='Continue']");
	
	public LoginPageClass(WebDriver driver) {
        this.driver = driver;
        this.util = new CommonUtility(driver);
    }

	public void loginMethod(WebElement element, String number) {
		driver.findElement(signInBtn).click();
		driver.findElement(phoneNumber).sendKeys(number);
		driver.findElement(continueBTN).click();
	}
	
	
	
}
