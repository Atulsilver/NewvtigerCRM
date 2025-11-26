package com.acs.vtigercrm.pages;

import com.acs.vtigercrm.or.LoginPageOr;
import com.acs.vtigercrm.utils.WebUtils;
import com.aventstack.extentreports.Status;

public class LoginPage extends LoginPageOr {
//	WebUtil wu=null;
	public LoginPage(WebUtils wuObject) {
		super(wuObject);
		wu = wuObject;
//		System.out.println("LoginPage class constructor exicuted");
		wu.getExtTest().log(Status.INFO, "LoginPage class constructor exicuted");

	}

	private WebUtils wu;

	public void validLogin() {

		wu.type(userNameEd, wu.getPropertyValue("username"), "user name box");

		wu.type(userPasswordEd,wu.getPropertyValue("password") , "password");

		wu.click(loginBt, "LoginButton");
	}

	public void invalidLogin() {
		wu.type(userNameEd, wu.getPropertyValue("username"), "user name box");

		wu.type(userPasswordEd, wu.getPropertyValue("password"), "password");

		wu.click(loginBt, "LoginButton");
	}
	

}
