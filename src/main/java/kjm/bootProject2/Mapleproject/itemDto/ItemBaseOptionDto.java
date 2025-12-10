package kjm.bootProject2.Mapleproject.itemDto;

import com.google.gson.annotations.SerializedName;

import lombok.Data;

@Data
public class ItemBaseOptionDto { //장비 기본옵션
	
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
    private String ignore_monster_armor;
    private String all_stat;
    private String max_hp_rate;
    private String max_mp_rate;
    private int base_equipment_level;
	
}
