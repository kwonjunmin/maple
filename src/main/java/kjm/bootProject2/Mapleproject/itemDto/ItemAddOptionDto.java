package kjm.bootProject2.Mapleproject.itemDto;

import com.google.gson.annotations.SerializedName;

import lombok.Data;

@Data
public class ItemAddOptionDto { // 추가옵션
	
	 private String str;
	    private String dex;
	    
	    @SerializedName("int")
	    private String intStat;
	    
	    private String luk;
	    private String max_hp;
	    private String max_mp;
	    private String attack_power;
	    private String magic_power;
	    private String armor;
	    private String speed;
	    private String jump;
	    private String boss_damage;
	    private String damage;
	    private String all_stat;
	    private int equipment_level_decrease;
	
	
}
