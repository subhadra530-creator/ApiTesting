package com.omrbranch.payload.productlist;

import Pojocom.omrbranch.productlist.ProductList_Input_Pojo;

public class ProductListPayload {
	

    	public ProductList_Input_Pojo createPProductListPayload(String categoryIdText , String pageNo) {
    		ProductList_Input_Pojo productList_Input_Pojo = new ProductList_Input_Pojo(categoryIdText , pageNo);
    		return productList_Input_Pojo;


    	}

	}


