package kjm.bootProject2.Mapleproject.itemDto;





import com.google.gson.annotations.SerializedName;

import lombok.Data;

@Data
public class ItemOptionDto {
	
	private String str; //힘
    private String dex; //덱스
    
    @SerializedName("int")
    private String intStat; // "int" 는 예약어라 변경 //인트
    
    private String luk; //럭
    private String max_hp; // hp
    private String max_mp; // mp
    private String attack_power; //공격력
    private String magic_power; // 마력
    private String armor;// 방어력
    private String speed; // 이동속도
    private String jump; // 점프력   
    private String boss_damage; //보스 몬스터 공격 시 데미지 %
    private String ignore_monster_armor; // 몬스터 방어율 무시 %
    private String all_stat; // 올스텟%
    private String damage; // 데미지 %
    private int equipment_level_decrease; //착용 레벨 감소
    private String max_hp_rate; // hp%
    private String max_mp_rate; // mp%
	
}
