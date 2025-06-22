package page_object;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class login {
	
public static WebDriver driver;

public login(WebDriver driver) {
	
	this.driver=driver;
	
	PageFactory.initElements(driver, this);
}
	//web element
@FindBy(id="login-username")
WebElement idname;

@FindBy(id="login-password")
WebElement idpassword;

@FindBy(xpath ="//button[@ type='submit']" )
WebElement login;


//actions

public void setusername(String user) {
idname.sendKeys(user);
}

public void setpassword(String pass)
{
	idpassword.sendKeys(pass);	
}
public void loginbutton() {
	login.click();
}

}