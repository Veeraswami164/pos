package page_object;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HRM {
public static WebDriver driver;

public HRM(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
@FindBy(xpath = "//a[@class='collapsed']")
WebElement hrm;
@FindBy(xpath = "//li[@class='active']")
WebElement dept;
@FindBy(xpath = "//button[@class='btn btn-info']")
WebElement add;
@FindBy(xpath = "//input[@required='required'][1]")
WebElement name;
@FindBy(xpath = "//input[@type='submit']")
WebElement but;

public void HRM() {
	hrm.click();
}
public void department() {
	dept.click();
}
public void addDepartment() {
	add.click();
}

public void setname(String na) {
	name.sendKeys(na);
}
public void submit() {
	but.click();
}
}












