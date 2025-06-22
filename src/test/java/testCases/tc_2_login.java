package testCases;

import org.testng.annotations.Test;

import page_object.login;

public class tc_2_login extends baseClass {
	public login ln;
	
@Test
(priority=1)
public void loginfuction() {
	
	ln=new login(driver);
	
	ln.setusername(rs.getString("Username"));
	log1.info("set user name successfully");
	
	ln.setpassword(rs.getString("password"));
	log1.info("set password successfully");
	
	ln.loginbutton();
	log1.info("login successfully");
}
}
