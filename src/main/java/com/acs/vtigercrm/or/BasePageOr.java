package com.acs.vtigercrm.or;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.acs.vtigercrm.utils.WebUtils;
import com.aventstack.extentreports.Status;

public class BasePageOr {
private WebUtils wu;
	
	public BasePageOr(WebUtils wuObject) {
		PageFactory.initElements(wuObject.getDriver(), this);
		
		wu = wuObject;

//		System.out.println("BasePageOR constructor exicuted ");
		wu.getExtTest().log(Status.INFO, "basePageOr class constructor exicuted");

	}
	

	@FindBy(xpath = "//img[@title='Create Lead...']")
	protected WebElement CreateLeadButton;

	@FindBy(xpath = "//a[text()='Leads']")
	protected WebElement LeadsModule;
	
	@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
	protected WebElement Administrator;
	
	@FindBy(linkText="Sign Out")
	protected WebElement SignOut;

}
