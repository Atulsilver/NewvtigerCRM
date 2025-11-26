package com.acs.vtigercrm.pages;

import com.acs.vtigercrm.or.CreateNewLeadPageOr;
import com.acs.vtigercrm.utils.WebUtils;
import com.aventstack.extentreports.Status;

public class CreateNewLeadPage extends CreateNewLeadPageOr {
	public CreateNewLeadPage(WebUtils wuObject) {
		super(wuObject);
		wu = wuObject;
		wu.getExtTest().log(Status.INFO, "CreateNewLeadPage class constructor exicuted");

	}

 private	WebUtils wu = null;

	public void createLeadByRequiredFieldOnly() {

		wu.type(lastNameEd, "atul", "lastname");

		wu.type(companyEd, "coding", "company name");

	}

	public void createLeadByRequiredFieldOnly2() {

		wu.type(lastNameEd, "atu", "lastname");

		wu.type(companyEd, "coding", "company name");

	}

	public void createLeadByRequiredFieldOnly3() {

		wu.type(lastNameEd, "at", "lastname");

		wu.type(companyEd, "coding", "company name");

	}
	
	
	public void createLeadByRequiredFieldOnly4() {

		wu.type(lastNameEd, "a", "lastname");

		wu.type(companyEd, "coding", "company name");

	}
	
	public void createLeadByAllField() {

	}

	public void creatLeadByFilledOnlyOneRequredField() {

	}

	public void clickOnSaveButton() {

		wu.click(createLeadSaveButton, "createLeadSaveButton");

	}

}
