package testCases;

import org.testng.annotations.Test;


import page_object.registration;

public class tc_1_registration extends baseClass {

	public registration rg;
	@Test
	public void  reistrationfunction() {
		rg=new registration(driver);
		
		rg.reglink();
		log1.info("click reg link");
		
		rg.Setusername(rs.getString("uname"));
		log1.info("enter user name successfully");
		
		rg.setemailid(rs.getString("email"));
		log1.info("enter email successfully");
		
		rg.setmobile(rs.getString("mbno"));
		log1.info("enter mobilr number");
		
		rg.setcompine(rs.getString("comname"));
		log1.info("enter eompeny name");
		
				rg.selectrole();
		log1.info("select the select role");
				
				rg.selectvalue();
		log1.info("select value");		
				
				rg.setpassword(rs.getString("password"));
		log1.info("enter password");
		
		rg.setconpassword(rs.getString("conpassword"));
		log1.info("enter conform password");
				
				rg.regbutton();
		log1.info("registration success fully");
	}
}
