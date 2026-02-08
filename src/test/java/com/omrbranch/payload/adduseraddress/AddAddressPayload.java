package com.omrbranch.payload.adduseraddress;


import com.omrbranch.Globaldata.GlobalData;

import Pojoadduseraddress.AddUserAddress_Input_Pojo;

public class AddAddressPayload {
	
		
	public AddUserAddress_Input_Pojo createAddUserAddress(
            String firstName,
            String lastName,
            String mobile,
            String apartment,
            String state,
            String city,
            String country,
            String zipcode,
            String address,
            String addressType) {

        // Convert String to int
        int stateId = GlobalData.getGlobalDataInstance().getStateId();
        int cityId = GlobalData.getGlobalDataInstance().getCityId();
        int countryId = Integer.parseInt(country);

        AddUserAddress_Input_Pojo addUserAddress_Input_Pojo =
                new AddUserAddress_Input_Pojo(
                        firstName,
                        lastName,
                        mobile,
                        apartment,
                        stateId,
                        cityId,
                        countryId,
                        zipcode,
                        address,
                        addressType
                );

        System.out.println(addUserAddress_Input_Pojo);
        return addUserAddress_Input_Pojo;


		}
}