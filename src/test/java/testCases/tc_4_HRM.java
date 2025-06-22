package testCases;


import org.testng.annotations.Test;

import page_object.HRM;

public class tc_4_HRM extends baseClass {

public HRM hrm;
@Test
(priority=2)
public void HRMdropdown() {
	hrm=new HRM(driver);
	
	hrm.HRM();
	log1.info("click hrm dropdown");
	
	hrm.department();
	log1.info("click the department");
	
	hrm.addDepartment();
	log1.info("click add department");
	
	hrm.setname(rs.getString("deptname"));
	log1.info("enter department name");
	
	hrm.submit();
	log1.info("click submit button");
	
}
}
