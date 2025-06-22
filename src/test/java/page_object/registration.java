package page_object;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class registration {
public static WebDriver driver;

public registration(WebDriver driver) {
this.driver=driver;
PageFactory.initElements(driver,this);
}

@FindBy(xpath = "//a[@class='signup']")
WebElement reglink;

@FindBy(xpath = "//input[@name='name']")
WebElement uname;

@FindBy(xpath = "//input[@name='email']")
WebElement uemail;

@FindBy(xpath = "//input[@id='register-phone']")
WebElement mbno;

@FindBy(xpath = "//input[@id='register-company']")
WebElement  coname;

@FindBy(xpath = "//select[@id='role-id']/option")
WebElement role;

@FindBy(xpath = "(//option[@value='1'])[1]")
WebElement admin;

@FindBy(id="password")
WebElement pass;

@FindBy(id="password-confirm")
WebElement conpass;

@FindBy(id="register")
WebElement regbutton;


public void reglink() {
	reglink.click();
}
	public void Setusername(String username) {
		uname.sendKeys(username);
	}
	public void setemailid(String mail) {
		uemail.sendKeys(mail);
	}
	public void setmobile(String mb) {
		mbno.sendKeys(mb);
	}
	public void setcompine(String cpname) {
	coname.sendKeys(cpname);
	}
	
	public void selectrole() {
		role.click();
   }
	public void selectvalue() {
		admin.click();
	}
	
	public void setpassword(String password) {
		pass.sendKeys(password);	
	}
	
	public void setconpassword(String conpas) {
		conpass.sendKeys(conpas);	
	}
	public void regbutton() {
		regbutton.click();
	}
}
