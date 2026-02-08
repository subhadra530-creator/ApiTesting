package com.omrbranch.payload.Updateseraddress;

import com.omrbranch.Globaldata.GlobalData;

import Pojocom.updateuseraddress.UpdateUserAddress_Input_Pojo;

public class UpdateUserAddressPayload {

	
	
	public UpdateUserAddress_Input_Pojo createUpdateUserAddress(
            String addressId,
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

        // Convert only numeric fields
		int stateId = GlobalData.getGlobalDataInstance().getStateId();
        int cityId = GlobalData.getGlobalDataInstance().getCityId();
        int countryId = Integer.parseInt(country);

        UpdateUserAddress_Input_Pojo updateUserAddress_Input_Pojo =
                new UpdateUserAddress_Input_Pojo(
                        addressId,     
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

        System.out.println(updateUserAddress_Input_Pojo);
        return updateUserAddress_Input_Pojo;
    }
}
