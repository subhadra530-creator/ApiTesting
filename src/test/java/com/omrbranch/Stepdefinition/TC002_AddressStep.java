package com.omrbranch.Stepdefinition;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;

import com.omrbranch.Endpoints.Endpoint;
import com.omrbranch.Globaldata.GlobalData;
import com.omrbranch.Utility.BaseClass;
import com.omrbranch.objectmanager.PayloadObjectManager;
import com.omrbranch.pojo.citylist.CityList_Output_Pojo;

import PojoSatelist.Datum;
import PojoSatelist.StateList_Output_Pojo;
import Pojoadduseraddress.AddUserAddress_Input_Pojo;
import Pojoadduseraddress.AddUserAddress_Output_Pojo;
import Pojocom.omrbranch.deleteaddress.DeleteAddress_Input_Pojo;
import Pojocom.omrbranch.deleteaddress.DeleteAddress_Output_Pojo;
import Pojocom.omrbranch.getuseraddress.GetUserAddress_Output_Pojo;
import Pojocom.updateuseraddress.UpdateUserAddress_Input_Pojo;
import Pojopostmanbasicauthlogin.PostmanBasicAuthLogin_Output_Pojo;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class TC002_AddressStep  extends BaseClass{
	
	Response response;

	  @Given("User logs in and generates token")
	    public void user_logs_in_and_generates_token() {

	        addHeader("accept", "application/json");

	        response = sendRequest("POST", Endpoint.LOGIN_BASIC_AUTH);

	        PostmanBasicAuthLogin_Output_Pojo loginResponse =
	                response.as(PostmanBasicAuthLogin_Output_Pojo.class);

	        String token = loginResponse.getData().getLogtoken();
	        System.out.println("Login token: " + token);

	        GlobalData.getGlobalDataInstance().setLogToken(token);
	    }
	
	  
	@Given("User adds headers for StateList")
	public void user_adds_headers_for_state_list() {
		addHeader("accept", "application/json");
	     
	}

	@When("User sends {string} request to StateList endpoint")
	public void user_sends_request_to_state_list_endpoint(String type) {
		response = sendRequest(type, Endpoint. STATE_LIST);
		int statusCode = getStatusCode(response);
		GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
	}

	@Then("User should verify the stateList response message matches {string} and save the state id")
	public void user_should_verify_the_state_list_response_message_matches_and_save_the_state_id(String string) {
		StateList_Output_Pojo stateList_Output_Pojo = response.as(StateList_Output_Pojo.class);
		ArrayList<Datum> stateList = stateList_Output_Pojo.getData();

		for (Datum eachStateList : stateList) {
		    String stateName = eachStateList.getName();
		    String expStateName = "Tamil Nadu";

		    if (stateName.equals("Tamil Nadu")) {
		      int  stateId = eachStateList.getId();
		        System.out.println("State id :" + stateId);
		        GlobalData.getGlobalDataInstance().setStateId(stateId);
				String stateIdText = String.valueOf(stateId);
				GlobalData.getGlobalDataInstance().setStateIdText(stateIdText);
		        Assert.assertEquals("Verify state name", expStateName, stateName);
		        System.out.println("State ID : " + stateId);

				break;
		        
		    }
		}

	} 
		 
	 @Given("User adds headers for CityList")
	  public void userAddsHeadersForCityList() {
	    // 2. Add Headers
	    List<Header> lstHeader = new ArrayList<>();
	    Header h1 = new Header("accept", "application/json");
	    Header h2 = new Header("Content-Type", "application/json");
	    Header h3 = new Header("Authorization","Bearer " + GlobalData.getGlobalDataInstance().getLogToken());
	    	   
	
	    
	    lstHeader.add(h1);
	    lstHeader.add(h2);
	    lstHeader.add(h3);

	    
	    Headers headers = new Headers(lstHeader);
	    addHeaders(headers);
	  }

	  @When("User adds request body with state id for city list")
	  public void userAddsRequestBodyWithStateIdForCityList() {

	    addPayload(PayloadObjectManager.getPayloadInstance().getCityListPayload()
	        .createCityList(GlobalData.getGlobalDataInstance().getStateIdText()));
	  }

	  @When("User sends {string} request to CityList endpoint")
	  public void userSendsRequestToCityListEndpoint(String type) {
		  
		  System.out.println("CityList request logtoken: " + GlobalData.getGlobalDataInstance().getLogToken());
		    System.out.println("CityList request stateId: " + GlobalData.getGlobalDataInstance().getStateIdText());
		    
	    response = sendRequest(type, Endpoint.CITY_LIST);
	    int statusCode = getStatusCode(response);

	    GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
	  }

	  @Then("User should verify the cityList response message matches {string} and save the city id")
	  public void userShouldVerifyTheCityListResponseMessageMatchesAndSaveTheCityId(String expCityName) {
	    CityList_Output_Pojo cityList_Output_Pojo = response.as(CityList_Output_Pojo.class);
	    ArrayList<com.omrbranch.pojo.citylist.Datum> cityList = cityList_Output_Pojo.getData();
	    for (com.omrbranch.pojo.citylist.Datum eachCityList : cityList) {
	      String cityName = eachCityList.getName();
	      if (cityName.equals(expCityName)) {
	        int cityIdNum = eachCityList.getId();
	        System.out.println(cityIdNum);
	        GlobalData.getGlobalDataInstance().setCityId(cityIdNum);
	        Assert.assertEquals("Verify city name", expCityName, cityName);
	        break;
	      }
	    }

	  }

	  
		  
		
			
			

		
	  //AddUserAddress
	  
	  @Given("User adds headers and bearer authorization for accessing address endpoints")
	  public void user_adds_headers_and_bearer_authorization_for_accessing_address_endpoints() {
		  List<Header> lstHeaders = new ArrayList<>();
			Header h1 = new Header("accept","application/json");
			Header h2 = new Header("Content-Type","application/json");
			Header h3 = new Header("Authorization","Bearer "+ GlobalData.getGlobalDataInstance().getLogToken());
			
			lstHeaders.add(h1);
			lstHeaders.add(h2);	
			lstHeaders.add(h3);	
			
			Headers headers = new Headers(lstHeaders);
			addHeaders(headers);	
	  }
	 
	
	  @When("User adds request body for add new address {string},{string},{string},{string},{string},{string},{string},{string},{string},{string}")
	  public void userAddsRequestBodyForAddNewAddress(String first_name, String last_name, String mobile,
				String apartment, String state, String city, String country, String zipcode, String address,
				String address_type) {

			AddUserAddress_Input_Pojo addUserAddress_Input_Pojo = PayloadObjectManager.getPayloadInstance()
					.getAddAddressPayload().createAddUserAddress(first_name, last_name, mobile, apartment, state, city, country,zipcode, address, address_type);
			
			addPayload(addUserAddress_Input_Pojo);

	  }	  	  
	
	  @Then("User sends {string} request to addUserAddress endpoint")
	  public void user_sends_request_to_add_user_address_endpoint(String type) {
		  response = sendRequest(type, Endpoint.ADD_USER_ADDRESS);
		    int statusCode = getStatusCode(response);
		    GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
	  }
	
	  @Then("User should verify the addUserAddress response message matches {string} and save the address id")
	  public void user_should_verify_the_add_user_address_response_message_matches_and_save_the_address_id(String string) {
		  AddUserAddress_Output_Pojo addUserAddress_Output_Pojo = response.as(AddUserAddress_Output_Pojo.class);
		  int address_id = addUserAddress_Output_Pojo.getAddress_id();
		  GlobalData.getGlobalDataInstance().setAddressId(address_id);
		  System.out.println(address_id);
		  String addressIdText = String.valueOf(address_id);
		  GlobalData.getGlobalDataInstance().setAddressIdText(addressIdText);
	  }
	  
	  //UpdateUserAddress
	  
	  @When("User adds request body to update address {string},{string},{string},{string},{string},{string},{string},{string},{string},{string}")
	  public void userAddsRequestBodyToUpdateAddress(
		        String first_name, String last_name, 
		        String mobile, String apartment, 
		        String state, String city, 
		        String country, String zipcode,
		        String address, String address_type) {

		  UpdateUserAddress_Input_Pojo updateUserAddress_Input_Pojo =
		            PayloadObjectManager.getPayloadInstance()
		            .getUpdateUserAddressPayload()
		            .createUpdateUserAddress(
		                    GlobalData.getGlobalDataInstance().getAddressIdText(),
		                    first_name, last_name, mobile,
		                    apartment, state, city,
		                    country, zipcode, address,
		                    address_type
		            );		 
		    addPayload(updateUserAddress_Input_Pojo);
	  }
	  
	  @When("User sends {string} request to updateUserAddress endpoint")
	  public void userSendsRequestToUpdateUserAddressEndpoint(String type) {
		  response = sendRequest(type, Endpoint.Update_User_Address);
		    int statusCode = getStatusCode(response);
		    GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
	  }
	  @Then("User should verify the updateUserAddress response message matches {string}")
	  public void userShouldVerifyTheUpdateUserAddressResponseMessageMatches(String string) {
		  
		  Pojocom.updateuseraddress.UpdateUserAddress_Output_Pojo updateUserAddress_Output_Pojo = response.as(Pojocom.updateuseraddress.UpdateUserAddress_Output_Pojo.class);
		  
		  String message = updateUserAddress_Output_Pojo.getMessage();
		  System.out.println(message);
	  }

	  
	  //GetUserAddress
	  
	  @Given("User adds headers and bearer authorization for accessing get address endpoints")
	  public void userAddsHeadersAndBearerAuthorizationForAccessingGetAddressEndpoints() {
		  List<Header> lstHeaders = new ArrayList<>();
			Header h1 = new Header("accept","application/json");
			Header h2 = new Header("Authorization","Bearer "+ GlobalData.getGlobalDataInstance().getLogToken());
			
			lstHeaders.add(h1);
			lstHeaders.add(h2);
			
			Headers headers = new Headers(lstHeaders);
			addHeaders(headers);
	  }
	  @When("User sends {string} request to GetUserAddress endpoint")
	  public void userSendsRequestToGetUserAddressEndpoint(String type) {
		  response = sendRequest(type, Endpoint.Get_User_Address);
		    int statusCode = getStatusCode(response);
		    GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
	  }
	  @Then("User should verify the GetUserAddress response message matches {string}")
	  public void userShouldVerifyTheGetUserAddressResponseMessageMatches(String string) {
		  GetUserAddress_Output_Pojo getUserAddress_Output_Pojo = response.as(GetUserAddress_Output_Pojo.class);
		  String message = getUserAddress_Output_Pojo.getMessage();
		  System.out.println(message);
	  }

	  //deleteaddress
	  
	  @When("User adds request body with address id")
	  public void userAddsRequestBodyWithAddressId() {
		  DeleteAddress_Input_Pojo deleteAddress_Input_Pojo = PayloadObjectManager.getPayloadInstance()
		 .getDeleteAddressPayload().creDeleteAddress_Input_Pojo(GlobalData.getGlobalDataInstance().getAddressIdText());
		 
		 addPayload(deleteAddress_Input_Pojo);
		   
	  }
	  @When("User sends {string} request to DeleteAddress endpoint")
	  public void userSendsRequestToDeleteAddressEndpoint(String type) {
		  
		  response = sendRequest(type, Endpoint.Delete_User_Address);
		    int statusCode = getStatusCode(response);
		    GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
	  }
	  @Then("User should verify the DeleteAddress response message matches {string}")
	  public void userShouldVerifyTheDeleteAddressResponseMessageMatches(String string) {
		  
		  DeleteAddress_Output_Pojo deleteAddress_Output_Pojo = response.as(DeleteAddress_Output_Pojo.class);
		  String message = deleteAddress_Output_Pojo.getMessage();
		  System.out.println(message);
	  }



}
		 
				
		

	


