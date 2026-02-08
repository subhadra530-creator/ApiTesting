package com.omrbranch.Stepdefinition;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;

import com.omrbranch.Endpoints.Endpoint;
import com.omrbranch.Globaldata.GlobalData;
import com.omrbranch.Utility.BaseClass;

import Pojocom.omrbranch.changeprofilepic.ChangeProfilePic_Output_Pojo;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class TC003_ChangeProfilePicStep extends BaseClass {

	Response response;
	String logtoken;

	@Given("User sets bearer authorization using the saved logtoken for profile picture endpoint")
	public void user_sets_bearer_authorization_using_the_saved_logtoken_for_profile_picture_endpoint() {

		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "multipart/form-data");
		Header h3 = new Header("Authorization", "Bearer " + GlobalData.getGlobalDataInstance().getLogToken());
		lstHeader.add(h1);
		lstHeader.add(h2);
		lstHeader.add(h3);

		Headers headers = new Headers(lstHeader);
		addHeaders(headers);

	}

	@Given("User sets multipart request body with valid image file for profile update")
	public void user_sets_multipart_request_body_with_valid_image_file_for_profile_update() {

		addMultipartFile("profile_picture",
				"C:\\Users\\jchan\\eclipse-workspace\\APIProject_Subata\\File\\WhatsApp Image 2026-01-20 at 2.41.02 PM.jpeg");
	}

	@When("User sends {string} request to the ChangeProfile endpoint")
	public void user_sends_request_to_the_change_profile_endpoint(String type) {

		response = sendRequest(type, Endpoint.Change_Profile_Pic);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);

	}

	@Then("User should verify the response message is {string}")
	public void user_should_verify_the_response_message_is(String expMessage) {

		ChangeProfilePic_Output_Pojo changeProfilePic_Output_Pojo = response.as(ChangeProfilePic_Output_Pojo.class);
		String actualMessage = changeProfilePic_Output_Pojo.getMessage();
		System.out.println(actualMessage);
		Assert.assertEquals("Verify profile update message", expMessage, actualMessage);

	}

}
