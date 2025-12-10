package kjm.bootProject2.Mapleproject.cashitemDto;

import com.google.gson.JsonElement;

import lombok.Data;

@Data
public class cashitem {
	
	 private String cash_item_equipment_part;
	    private String cash_item_equipment_slot;
	    private String cash_item_name;
	    private String cash_item_icon;
	    private String cash_item_description;
	    private Object[] cash_item_option;  
	    private String date_expire;
	    private String date_option_expire;
	    private String cash_item_label;
	    private JsonElement cash_item_coloring_prism;
	    private String item_gender;
	    private Object[] skills;            
	    private String freestyle_flag;
	
	
}
