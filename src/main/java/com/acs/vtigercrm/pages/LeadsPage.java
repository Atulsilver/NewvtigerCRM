package com.acs.vtigercrm.pages;

import org.openqa.selenium.support.PageFactory;

import com.acs.vtigercrm.or.LeadsPageOr;
import com.acs.vtigercrm.utils.WebUtils;

public class LeadsPage extends LeadsPageOr {

	
		
		public LeadsPage(WebUtils wuObject) {
			super();
			 wu=wuObject;
				PageFactory.initElements(wu.getDriver(), this);

		}

		WebUtils wu=null;
		
	
	}


