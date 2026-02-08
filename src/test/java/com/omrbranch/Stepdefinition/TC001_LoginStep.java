package com.omrbranch.Stepdefinition;

import org.junit.Assert;

import com.omrbranch.Endpoints.Endpoint;

import com.omrbranch.Globaldata.GlobalData;
import com.omrbranch.Utility.BaseClass;

import Pojopostmanbasicauthlogin.PostmanBasicAuthLogin_Output_Pojo;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

public class TC001_LoginStep extends BaseClass {
Response response;

@Given("User adds required login headers")
public void userAddsRequiredLoginHeaders() {
	addHeader("accept", "application/json");
    
}
@When("User adds basic authentication for login")
public void userAddsBasicAuthenticationForLogin() {
	addBasicAuth(getUserName(), getPassword());
}
@When("User sends {string} request to the login endpoint")
public void userSendsRequestToTheLoginEndpoint(String type) {
	response = sendRequest(type, Endpoint.LOGIN_BASIC_AUTH);
	int statusCode = getStatusCode(response);
	GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
}

@Then("User should verify the login response body contains firstName {string} and save the logtoken")
public void userShouldVerifyTheLoginResponseBodyContainsFirstNameAndSaveTheLogtoken(String expFirstName) {
	
	PostmanBasicAuthLogin_Output_Pojo postmanBasicAuthLogin_Output_Pojo = response.as(PostmanBasicAuthLogin_Output_Pojo.class);
	String actFirstName = postmanBasicAuthLogin_Output_Pojo.getData().getFirst_name();
	Assert.assertEquals("Verify first name login response",expFirstName,actFirstName);
	
	
	 String logtoken = postmanBasicAuthLogin_Output_Pojo.getData().getLogtoken(); // assuming JSON has "token"
	    GlobalData.getGlobalDataInstance().setLogToken(logtoken);
	    System.out.println("Login token saved: " + logtoken);
	
	
	    
		// Save token to GlobalData
		String logToken = postmanBasicAuthLogin_Output_Pojo.getData().getLogtoken();

		Assert.assertNotNull("Login token is null", logToken);

		GlobalData.getGlobalDataInstance().setLogToken(logToken);

		System.out.println("Saved logToken in GlobalData: " + logToken);
}




}




