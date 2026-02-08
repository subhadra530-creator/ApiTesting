package com.omrbranch.payload.manageuserfavourite;

import com.omrbranch.Globaldata.GlobalData;
import com.omrbranch.objectmanager.PayloadObjectManager;

import Pojocom.omrbranch.manageuserfavourite.ManageUserFavourite_Input_Pojo;

public class ManageUserFavourites {
	
	

	public ManageUserFavourite_Input_Pojo createManageUserFavourites(
            String productItText,
            String variationIdText) {

        return new ManageUserFavourite_Input_Pojo(productItText, variationIdText);
    }
}