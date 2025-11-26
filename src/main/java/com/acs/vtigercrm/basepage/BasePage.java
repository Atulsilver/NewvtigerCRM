package com.acs.vtigercrm.basepage;

import com.acs.vtigercrm.or.BasePageOr;
import com.acs.vtigercrm.utils.WebUtils;
import com.aventstack.extentreports.Status;

public class BasePage extends BasePageOr{
	private WebUtils wu;
	public BasePage(WebUtils wuObject) {
		super(wuObject);

		wu = wuObject;
		
//		System.out.println("I am base page constructor");
		wu.getExtTest().log(Status.INFO, "BasePage class constructor exicuted");

	}

	
	
	public void logout() {
		wu.mouseOver(Administrator);
//		System.out.println("successfully mouse over on administrator");
		wu.getExtTest().log(Status.INFO, "successfully mouse over on administrator");
		wu.clickByActions(SignOut);
//		System.out.println("successfully click on sign out");
		wu.getExtTest().log(Status.INFO, "successfully click on sign out");
	}

	public void clickCalanderLink() {

	}

	public void clickLeadsModule() {

		wu.click(LeadsModule, "leads");

	}

	public void clickOrganisationLink() {

	}

	public void clickContactLink() {

	}

	public void clickOpportunitiesLink() {

	}

	public void clickProductsLink() {

	}

	public void clickDocumentsLink() {

	}

	public void clickEmailLink() {

	}

	public void clickTroubleTicketLink() {

	}

	public void clickDashbordLink() {

	}

	public void clickMoreLink() {

	}

	public void clickQuickCreateDropdown() {

	}

	public void clickOnCreateLeadButton() {

		wu.click(CreateLeadButton, "CreateLead Button");

	}

}
