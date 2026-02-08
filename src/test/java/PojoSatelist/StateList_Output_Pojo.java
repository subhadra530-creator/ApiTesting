package PojoSatelist;

import java.util.ArrayList;

import lombok.Data;

@Data
public class StateList_Output_Pojo {
	
	private int status;
	 private String message;
	 private ArrayList<Datum> data;

}
