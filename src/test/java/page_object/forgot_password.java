package page_object;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class forgot_password {
 public static WebDriver driver;
 
 public forgot_password(WebDriver driver) {
	 this.driver=driver;
	 PageFactory.initElements(driver, this);
 }
 
 @FindBy(xpath = "//a[@class='forgot-pass']")
 WebElement fglink;
 
 @FindBy(id="email")
 WebElement mail;
 
 @FindBy(xpath = "//button[@type='submit']")
 WebElement button;
 
 public void forgotlink() {
 fglink.click();
 }
 public void setemail(String email) {
	 mail.sendKeys(email); 
 }
 
 public void forgotbutton() {
	 button.click(); 
 }
}
