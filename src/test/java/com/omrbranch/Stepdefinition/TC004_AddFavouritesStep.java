package com.omrbranch.Stepdefinition;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;

import com.omrbranch.Endpoints.Endpoint;
import com.omrbranch.Globaldata.GlobalData;
import com.omrbranch.Utility.BaseClass;
import com.omrbranch.objectmanager.PayloadObjectManager;

import Pojocom.omrbranch.categorylist.CategoryList_Output_pojo;
import Pojocom.omrbranch.categorylist.ChildCatList;
import Pojocom.omrbranch.categorylist.Datum;
import Pojocom.omrbranch.getuserfavourite.GetUserFavourites_Output_Pojo;
import Pojocom.omrbranch.manageuserfavourite.ManageUserFavourite_Input_Pojo;
import Pojocom.omrbranch.manageuserfavourite.ManageUserFavourite_Output_Pojo;
import Pojocom.omrbranch.productlist.Option;
import Pojocom.omrbranch.productlist.ProductList_Input_Pojo;
import Pojocom.omrbranch.productlist.ProductList_Output_Pojo;
import Pojocom.omrbranch.productlist.Variation;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class TC004_AddFavouritesStep extends BaseClass {
	
		Response response;
		String logToken;

		//Category

		@Given("User sets headers for category list")
		public void userSetsHeadersForCategoryList() {
			addHeader("accept", "application/json");
		}
		
		@When("User sends {string} request to the CategoryList endpoint")
		public void userSendsRequestToTheCategoryListEndpoint(String type) {
			response = sendRequest(type, Endpoint.Category_List);
	        int statusCode = getStatusCode(response);
	        GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
		}
		
		@Then("User should verify the category response message is {string}")
		public void userShouldVerifyTheCategoryResponseMessageIs(String expResonse) {
			CategoryList_Output_pojo categoryList_Output_Pojo = response.as(CategoryList_Output_pojo.class);
			String actResponse = categoryList_Output_Pojo.getMessage();
			Assert.assertEquals("Verify the message",expResonse , actResponse);
		}
		
		@Then("User saves the category ID for main category {string} and subcategory {string}")
		public void userSavesTheCategoryIDForMainCategoryAndSubcategory(String expGrocery, String expFruitandNuts) {
			CategoryList_Output_pojo categoryList_Output_Pojo = response.as(CategoryList_Output_pojo.class);
			
			ArrayList<Datum> data = categoryList_Output_Pojo.getData();
			
			for (Datum datum : data) {
				//main cate
				String name = datum.getName();
				if (name.equals("Grocery")) {
					String actResultGrocery = datum.getName();
					System.out.println(actResultGrocery);
					Assert.assertEquals("Verify the message",expGrocery , actResultGrocery);
					
					ArrayList<ChildCatList> child_cat_list = datum.getChild_cat_list();
					
					for (ChildCatList childCatList : child_cat_list) {
						String ChildCategoryName = childCatList.getName();
						if (ChildCategoryName.equals("Fruit & Nuts")) {
							String actResultFruitandNuts = childCatList.getName();
							Assert.assertEquals("Verify the message",expFruitandNuts , actResultFruitandNuts);
							int categoryId = childCatList.getId();
							String categoryIdText = String.valueOf(categoryId);
							GlobalData.getGlobalDataInstance().setCategoryIdText(categoryIdText);
							System.out.println("category id :" + categoryId + " is " + ChildCategoryName);
							break;
						}
					}
				}
			}
		}
		
		//product list
		

			@Given("User sets headers for product list")
			public void userSetsHeadersForProductList() {
				List<Header> lstHeaders = new ArrayList<>();
				Header h1 = new Header("accept","application/json");
				Header h2 = new Header("Content-Type","application/json");
				
				lstHeaders.add(h1);
				lstHeaders.add(h2);	
						
				Headers headers = new Headers(lstHeaders);
				addHeaders(headers);	
			}
			@Given("User sets request body with saved category ID and page number {string}")
			public void userSetsRequestBodyWithSavedCategoryIDAndPageNumber(String pageNo) {
				ProductList_Input_Pojo productListPayload = PayloadObjectManager.getPayloadInstance().getProductListPayload().
						createPProductListPayload(GlobalData.getGlobalDataInstance().getCategoryIdText(),pageNo );
				String actResponse = productListPayload.getPage_no();
				Assert.assertEquals("Verify the message",pageNo , actResponse);
				addPayload(productListPayload);
			}
			@When("User sends {string} request to the ProductList endpoint")
			public void userSendsRequestToTheProductListEndpoint(String type) {
				response = sendRequest(type, Endpoint.Product_List);
		        int statusCode = getStatusCode(response);
		        GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
			}
			@Then("User should verify the product response message is {string}")
			public void userShouldVerifyTheProductResponseMessageIs(String expResponse) {
				ProductList_Output_Pojo productList_Output_Pojo = response.as(ProductList_Output_Pojo.class);
				String actResponse = productList_Output_Pojo.getMessage();
				Assert.assertEquals("Verify the message",expResponse , actResponse);
			}
			@Then("User saves the variant ID of product {string}")
			public void userSavesTheVariantIDOfProduct(String expResponse) {
				ProductList_Output_Pojo productList_Output_Pojo = response.as(ProductList_Output_Pojo.class);
				ArrayList<Pojocom.omrbranch.productlist.Datum> data = productList_Output_Pojo.getData();
				
				for (Pojocom.omrbranch.productlist.Datum datum : data) {
					String name = datum.getName();
					
					if (name.equals("Happilo 100% Natural Premium California Almonds | Premium Badam Giri")) {
						String actResponse = datum.getName();
						Assert.assertEquals("Verify the message",expResponse , actResponse);
						ArrayList<Variation> variations = datum.getVariations();
						
						for (Variation eachVariations : variations) {
//							System.out.println(eachVariations);
							String specifications = eachVariations.getSpecifications();					
							if(specifications.equals("1 kg")) {
								ArrayList<Option> options = eachVariations.getOptions();
								
								for (Option datum2 : options) {
									int product_id = datum2.getProduct_id();
									String productId = String.valueOf(product_id);
									
									System.out.println("Production id of Nuts & Seeds - Raw Peanut :" + product_id);
									int variation_id = datum2.getVariation_id();
									String variationId = String.valueOf(variation_id);
									
									System.out.println("variation id of 1kg :" +variation_id);
									break;
								}
							}
						}
					}		
					
				}
				
				for (Pojocom.omrbranch.productlist.Datum datum : data) {
					String name = datum.getName();
					if (name.equals("Nuts & Seeds - Raw Peanut")) {
						ArrayList<Variation> variations = datum.getVariations();
						
						for (Variation eachVariations : variations) {
//							System.out.println(eachVariations);
							String specifications = eachVariations.getSpecifications();					
							if(specifications.equals("1 kg")) {
								ArrayList<Option> options = eachVariations.getOptions();
								
								for (Option datum2 : options) {
									int product_id = datum2.getProduct_id();
									String productId = String.valueOf(product_id);
									GlobalData.getGlobalDataInstance().setProductIdText(productId);
									System.out.println("Production id of Nuts & Seeds - Raw Peanut :" + product_id);
									int variation_id = datum2.getVariation_id();
									String variationId = String.valueOf(variation_id);
									GlobalData.getGlobalDataInstance().setVariationIdText(variationId);
									System.out.println("variation id of 1kg :" +variation_id);
									
			                        GlobalData.getGlobalDataInstance().setVariantId(variation_id);

									break;
								}
							}
						}
					}		
					
				}
				
				
			}
			@Then("User should verify the specification is {string}")
			public void userShouldVerifyTheSpecificationIs(String expResponse) {
				ProductList_Output_Pojo productList_Output_Pojo = response.as(ProductList_Output_Pojo.class);
				ArrayList<Pojocom.omrbranch.productlist.Datum> data = productList_Output_Pojo.getData();
				
				for (Pojocom.omrbranch.productlist.Datum datum : data) {
					String name = datum.getName();
					
					if (name.equals("Happilo 100% Natural Premium California Almonds | Premium Badam Giri")) {
										
						ArrayList<Variation> variations = datum.getVariations();
						
						for (Variation eachVariations : variations) {
//							System.out.println(eachVariations);
							String specifications = eachVariations.getSpecifications();					
							if(specifications.equals("500 g")) {
								String actResponse = eachVariations.getSpecifications();
								Assert.assertEquals("Verify the message",expResponse , actResponse);
							}
						}
					}
					
				}
			}
			
			
			// fav
			
			@Given("User sets bearer authorization using the saved logtoken for favourites")
			public void userSetsBearerAuthorizationUsingTheSavedLogtokenForFavourites() {
				List<Header> lstHeader = new ArrayList<Header>();
				Header h1 = new Header("accept", "application/json");
				Header h2 = new Header("Content-Type", "application/json");
				Header h3 = new Header("Authorization", "Bearer " + logToken);
				lstHeader.add(h1);
				lstHeader.add(h2);
				lstHeader.add(h3);

				Headers headers = new Headers(lstHeader);
				addHeaders(headers);

			}

			 @Given("User sets request body with saved variant ID to add to favourites")
			    public void userSetsRequestBodyWithSavedVariantIDToAddToFavourites() {

				 String productIDText = GlobalData.getGlobalDataInstance().getProductIdText();
					String variantIDText = GlobalData.getGlobalDataInstance().getVariantIDText();

					System.out.println(productIDText);
					System.out.println(variantIDText);

					ManageUserFavourite_Input_Pojo manageUserFavourites_Input_Pojo = PayloadObjectManager.getPayloadInstance()
							.getManageUserFavourites().createManageUserFavourites(productIDText, variantIDText);
					addPayload(manageUserFavourites_Input_Pojo);


			    }
			 @When("User Sends {string} request to the ManageFavourites endpoint") // ✓ match feature exactly

//			@When("User sends {string} request to the ManageFavourites endpoint")
			public void userSendsRequestToTheManageFavouritesEndpoint(String type) {

				 response = sendRequest(type, Endpoint.Manager_user_favourite); // ✓ send request
				 int statusCode = getStatusCode(response);
					System.out.println(statusCode);
					GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
				}

			@Then("User should verify the favourites response message is  {string}")
			public void userShouldVerifyTheFavouritesResponseMessageIs(String expMessage) {
				ManageUserFavourite_Output_Pojo manageFavourite_Output_Pojo = response
						.as(ManageUserFavourite_Output_Pojo.class);
				String actMessage = manageFavourite_Output_Pojo.getMessage();
				System.out.println(actMessage);

				Assert.assertEquals("Verify the ManagerUserFav Message", expMessage, actMessage);
			}

			@When("User Sends {string} request to the GetFavourites endpoint")      // ✓ match feature exactly
			public void userSendsRequestToTheGetFavouritesEndpoint(String type) {

				 response = sendRequest(type, Endpoint.Get_user_favourites);   // ✓ send GET request
				    int statusCode = response.getStatusCode();
				    System.out.println("Status Code: " + statusCode);             // ✓ debug
				    Assert.assertTrue("Verify status code", statusCode == 200);  // ✓ assert
					GlobalData.getGlobalDataInstance().setStatusCode(statusCode);
			}

			@Then("User should verify the favourites list response message is {string}")
			public void userShouldVerifyTheFavouritesListResponseMessageIs(String expMessage) {

				GetUserFavourites_Output_Pojo getUserFavourite_Output_Pojo = response.as(GetUserFavourites_Output_Pojo.class);
				String actMessage = getUserFavourite_Output_Pojo.getMessage();
				System.out.println(actMessage);
				Assert.assertEquals("Verify the GetUserFavMessage", expMessage, actMessage);
			}

		}
			

				



	
