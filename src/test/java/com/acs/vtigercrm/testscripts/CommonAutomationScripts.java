package com.acs.vtigercrm.testscripts;

import java.lang.reflect.Method;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import com.acs.vtigercrm.pages.HomePage;
import com.acs.vtigercrm.pages.LoginPage;
import com.acs.vtigercrm.utils.WebUtils;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;


public class CommonAutomationScripts {


	protected WebUtils wu;
	protected ExtentReports ext;


	///////////////////////////////////   before suite  //////////////////////////////////////
	@BeforeSuite
	public void beforeSuite(){
		ExtentSparkReporter esr =new ExtentSparkReporter("extentReport.html");
		ext = new ExtentReports();
		ext.attachReporter(esr);
		System.out.println("before suite method run");
	}



	///////////////////////////////////   before class  //////////////////////////////////////

	/*
	 * @Parameters("browserName")
	 * 
	 * @BeforeClass public void beforeTestClass(String browserName) { wu = new
	 * WebUtil();
	 * 
	 * wu.launchBrowser(browserName); System.out.println(browserName +
	 * "is launched by before class method ");
	 * 
	 * }
	 */

	///////////////////////////////////   before method  //////////////////////////////////////


	@BeforeMethod
	public void beforeTestCase(Method methodName) {
		String tcname=methodName.getName();
		wu = new WebUtils();
		wu.createExtentTest(ext, tcname);
		wu.launchBrowser(wu.getPropertyValue("browserC"));
		wu.openUrl(wu.getPropertyValue("url"));
		LoginPage lp = new LoginPage(wu);
		lp.validLogin();
		wu.getExtTest().log(Status.INFO, "url hit and valid login successfully by before method ");
		//System.out.println("url hit and valid login successfully by before method ");

	}


	///////////////////////////////////   after method  //////////////////////////////////////

	@AfterMethod
	public void afterTestCase(ITestResult itr, Method methodName) {

		if(!itr.isSuccess()) {
			//String userdir=System.getProperty("user.dir");
			//String screenshootpath=userdir+"\\Reports\\" + methodName.getName()+ ".png";

			String base64=wu.screenshotFullPage();
			wu.getExtTest().addScreenCaptureFromBase64String(base64,methodName.getName());
			
			//wu.getExtTest().addScreenCaptureFromPath(screenshootpath);
		}

		HomePage hp=new HomePage(wu);
		hp.logout();
		wu.getExtTest().log(Status.INFO,"logout successfully by after method ");
		//System.out.println("logout successfully by after method ");
		//ext.flush();
		wu.closeAllWindow();
		wu.getExtTest().log(Status.INFO, "closed all browser by after Method");
		ext.flush();
		//System.out.println("closed all browser by after class method");

	}


	///////////////////////////////////   before class  //////////////////////////////////////

	/*
	 * @AfterClass public void afterTestClass() {
	 * 
	 * wu.closeAllWindow();
	 * System.out.println("closed all browser by after class method");
	 * wu.getExtTest().log(Status.INFO,
	 * "url hit and valid login successfully by before method ");
	 * 
	 * 
	 * }
	 */

}
