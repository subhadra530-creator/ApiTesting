package Pojocom.omrbranch.favouritesremoved;

import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)

public class GetUserFavouritesRemoved_Output_Pojo {

	private int status;
	private String message;
	
	
}
