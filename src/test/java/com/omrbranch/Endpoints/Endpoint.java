package com.omrbranch.Endpoints;


	

	/**
	 * =============================================================== Interface
	 * Name : Endpoint Project : OMR Branch API Automation Framework
	 *
	 * Purpose: - Central place to maintain all API endpoint paths - Uses relative
	 * URLs (baseURI handled by BaseClass)
	 *
	 * Author : Velmurugan
	 * ===============================================================
	 */
public interface Endpoint {
	  String LOGIN_BASIC_AUTH = "/api/postmanBasicAuthLogin";
	  String STATE_LIST = "/api/stateList";
	  String CITY_LIST = "/api/cityList";
	  String ADD_USER_ADDRESS = "/api/addUserAddress";
      String Set_Address ="/api/setAddress";
      String Create_Order ="/api/createOrder";
      String Get_Cart_Items ="/api/getCartItems";
      String Add_To_Cart = "/api/addToCart";
      String Clear_Cart_List = "api/clearCart";
      String Product_List = "api/productList";
      String Category_List = "api/categoryList";
      String Update_User_Address = "api/updateUserAddress";
      String Get_User_Address = "/api/getUserAddress";
      String Delete_User_Address = "/api/deleteAddress";
      String Manager_user_favourite = "/api/manageUserFavourite";
      String Get_user_favourites = "/api/getUserFavourites";
      String Change_Profile_Pic = "api/changeProfilePic" ;
	}

	

