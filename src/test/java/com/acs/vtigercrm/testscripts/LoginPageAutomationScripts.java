package com.acs.vtigercrm.testscripts;

import java.lang.reflect.Method;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.acs.vtigercrm.pages.LoginPage;
import com.acs.vtigercrm.utils.WebUtils;
import com.aventstack.extentreports.Status;

public class LoginPageAutomationScripts extends CommonAutomationScripts {



	///////////////////////////////////  Overridden before method  //////////////////////////////////////

    @Override
	@BeforeMethod
	public void beforeTestCase(Method methodName) {

		wu = new WebUtils();

		String tcname=methodName.getName();
		wu.createExtentTest(ext, tcname);

		wu.launchBrowser(wu.getPropertyValue("browserC"));

		wu.openUrl(wu.getPropertyValue("url"));
//		LoginPage lp = new LoginPage(wu);
//		lp.validLogin();

		//System.out.println("url hit and valid login successfully by before method ");
		wu.getExtTest().log(Status.INFO, "browser launch and url hit successfully by overridden before method ");

	}


	//////////////////////////////////   TestCase = 001 varifyValidlogin()   ///////////////////////////////////////


	@Parameters()
	@Test 
	public void varifyValidlogin() {
		LoginPage lp = new LoginPage(wu); lp.validLogin();}


	//////////////////////////////////TestCase = 002 varifyInvalidlogin()   ///////////////////////////////////////


	public void varifyInvalidlogin() {

	}


}
