package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {
	private WebDriver driver;
//	By gender = By.id("gender-female");
//	By firstname = By.id("FirstName");
//	By lastname = By.id("LastName");
//	By email_address = By.id("Email");
//	By password = By.id("Password");
//	By checkpass = By.id("ConfirmPassword");
//	By register = By.id("register-button");
	By login_button = By.cssSelector("a.ico-login");
	By login_Email = By.id("Email");
	By login_password = By.id("Password");
	By login_button1 = By.xpath("//*[@id=\"main\"]/div/div/div/div[2]/div[1]/div[2]/form/div[3]/button");
	
	
public RegisterPage(WebDriver driver) {
	this.driver = driver;
}
//public void Register_Account(String fname,String lname,String email,String pass,String cpass) {
//	driver.findElement(gender).click();
//	driver.findElement(firstname).sendKeys(fname);
//	driver.findElement(lastname).sendKeys(lname);
//	driver.findElement(email_address).sendKeys(email);
//	driver.findElement(password).sendKeys(pass);
//	driver.findElement(checkpass).sendKeys(cpass);
//	driver.findElement(register).click();
//	
//}
public void Login_account(String email,String pass) {
	  driver.findElement(login_button).click();
	  driver.findElement(login_Email).sendKeys(email);
	  driver.findElement(login_password).sendKeys(pass);
	  driver.findElement(login_button1).click();  
}



}