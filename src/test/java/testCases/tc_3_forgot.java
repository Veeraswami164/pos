package testCases;

import org.testng.annotations.Test;

import page_object.forgot_password;

public class tc_3_forgot extends baseClass{

	public forgot_password fp;
	@Test
	public void forgot_passwordfunction() {
		fp=new forgot_password(driver);
		
		
		
		fp.forgotlink();
		log1.info("click the forgot link");
		
		fp.setemail(rs.getString("email"));
		log1.info("enter email successfully");
		
		fp.forgotbutton();
		log1.info("click the forgot password button");
		
	}
	
	
	
	
	
	
	
}
