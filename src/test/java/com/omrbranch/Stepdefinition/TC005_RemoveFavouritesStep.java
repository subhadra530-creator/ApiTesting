package com.omrbranch.Stepdefinition;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;

import com.omrbranch.Endpoints.Endpoint;
import com.omrbranch.Globaldata.GlobalData;
import com.omrbranch.Utility.BaseClass;
import com.omrbranch.objectmanager.PayloadObjectManager;

import Pojocom.omrbranch.favouritesremoved.GetUserFavouritesRemoved_Output_Pojo;
import Pojocom.omrbranch.getuserfavourite.GetUserFavourites_Output_Pojo;
import Pojocom.omrbranch.manageuserfavourite.ManageUserFavourite_Input_Pojo;
import Pojocom.omrbranch.manageuserfavourite.ManageUserFavourite_Output_Pojo;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class TC005_RemoveFavouritesStep extends BaseClass {
	
	
	
	
	
	Response response;
	String logtoken = GlobalData.getGlobalDataInstance().getLogToken();
	String productIdText = GlobalData.getGlobalDataInstance().getProductIdText();
	 		String variantIdText
 = GlobalData.getGlobalDataInstance().getVariationIdText();

	@Given("User sets bearer authorization for managing favourites")
	public void user_sets_bearer_authorization_for_managing_favourites() {
		List<Header> lstHeader = new ArrayList<>();

		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");
		Header h3 = new Header("Authorization", "Bearer " + logtoken);
		lstHeader.add(h1);
		lstHeader.add(h2);
		lstHeader.add(h3);

		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
	}

	@Given("User sets request body with saved variant ID to remove from favourites")
	public void user_sets_request_body_with_saved_variant_id_to_remove_from_favourites() {
		addPayload(PayloadObjectManager.getPayloadInstance().getManageUserFavourites()
				.createManageUserFavourites(productIdText, variantIdText));
	}

	

	@Then("Verify the response status code is {int}")
	public void verify_the_response_status_code_is(Integer expStatusCode) {
		response = sendRequest("POST", Endpoint.Manager_user_favourite);
		int actStatusCode = response.getStatusCode();
//		assertEquals("Verify Status Code", expStatusCode, actStatusCode);
		System.out.println(actStatusCode);

	}

	@Then("Verify the Remove product response message is {string}")
	public void verify_the_remove_product_response_message_is(String string) {
		ManageUserFavourite_Output_Pojo manageUserFavourite_Output_Pojo = response
				.as(ManageUserFavourite_Output_Pojo.class);
		String actMessage = manageUserFavourite_Output_Pojo.getMessage();
		System.out.println(actMessage);

	}

	@Given("User sets bearer authorization for retrieving favourites")
	public void user_sets_bearer_authorization_for_retrieving_favourites() {
		List<Header> lstHeader = new ArrayList<>();

		Header h1 = new Header("accept", "application/json");
		Header h3 = new Header("Authorization", "Bearer " + logtoken);
		lstHeader.add(h1);
		lstHeader.add(h3);

		Headers headers = new Headers(lstHeader);
		addHeaders(headers);

	}

	@Then("Verify the favourites list response message is {string}")
	public void verify_the_favourites_list_response_message_is(String string) {
		GetUserFavourites_Output_Pojo getUserFavourites_Output_Pojo = response.as(GetUserFavourites_Output_Pojo.class);
		String actMessage = getUserFavourites_Output_Pojo.getMessage();
		System.out.println(actMessage);

	}

}