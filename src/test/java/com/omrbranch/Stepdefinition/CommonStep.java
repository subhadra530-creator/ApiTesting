package com.omrbranch.Stepdefinition;

import org.junit.Assert;

import com.omrbranch.Globaldata.GlobalData;

import io.cucumber.java.en.Then;

public class CommonStep {



	
		@Then("User should verify the status code is {int}")
		public void user_should_verify_the_status_code_is(int expStatusCode) {
		   int actstatusCode = GlobalData.getGlobalDataInstance().getStatusCode();
		   Assert.assertEquals("successfully",expStatusCode, actstatusCode);
		}
	}
