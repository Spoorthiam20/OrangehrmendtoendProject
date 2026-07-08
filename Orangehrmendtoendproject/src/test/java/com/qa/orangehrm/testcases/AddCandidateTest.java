package com.qa.orangehrm.testcases;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qa.orangehrm.basetest.BaseTest;
import com.qa.orangehrm.pageobjects.RecruitmentPage;
import com.qa.orangehrm.utilities.FakeData;

public class AddCandidateTest extends BaseTest{
	@BeforeMethod
	public void precondition() {
		dbg=lp.enterDetails(Usern, passw);
		
	}
	@Test
	public void ClickModuleandEnterDetails() {
		rp=(RecruitmentPage) dbg.selectModule("Recruitment");
		rp.clickOnCandidates();
		rp.clickOnAddButton();
		
		String firstname =FakeData.getfn();
		String middlename =FakeData.getMn();
		String lastname =FakeData.getln();
		String email =FakeData.getEmail();
		
		rp.addDetails(firstname, middlename, lastname, email);
		
	}
	

}
