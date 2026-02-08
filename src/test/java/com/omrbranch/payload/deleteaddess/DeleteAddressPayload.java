package com.omrbranch.payload.deleteaddess;

import Pojocom.omrbranch.deleteaddress.DeleteAddress_Input_Pojo;

public class DeleteAddressPayload {

	
	public DeleteAddress_Input_Pojo creDeleteAddress_Input_Pojo(String addressIdText) {
		DeleteAddress_Input_Pojo deleteAddress_Input_Pojo = new DeleteAddress_Input_Pojo(addressIdText);
		System.out.println(deleteAddress_Input_Pojo);
		return deleteAddress_Input_Pojo;
}

}