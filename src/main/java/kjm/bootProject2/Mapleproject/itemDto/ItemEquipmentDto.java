package kjm.bootProject2.Mapleproject.itemDto;

import com.google.gson.annotations.SerializedName;

import lombok.Data;

@Data
public class ItemEquipmentDto { // 캐릭터가 착용하고있는 장비 아이템
	
	   
	 private String item_equipment_part;

	 
	 //style="color: lightgreen;"
	 //style="color: #FFD580;"
	 //style="color: #8470FF;"
	 /**
	     * 장비가 장착된 슬롯
	     * - 메인 배열: "item_equipment_slot"
	     * - 프리셋 배열: "equipment_slot"
	     * Gson에서는 JsonAlias가 안 되므로
	     * @SerializedName에 배열 형태로 처리
	     */
	    @SerializedName(value = "item_equipment_slot", alternate = {"equipment_slot"})
	    private String item_equipment_slot;

	    /** 아이템 이름 */
	    private String item_name;

	    /** 아이템 아이콘 URL */
	    private String item_icon;

	    /** 아이템 설명 */
	    private String item_description;

	    /** 외형 이름(스킨) */
	    private String item_shape_name;

	    /** 외형 아이콘 URL */
	    private String item_shape_icon;

	    /** 착용 가능 성별 */
	    private String item_gender;

	    /** 최종 옵션 합산(기본+추가+강화 등 총합) */
	    private ItemOptionDto item_total_option;

	    /** 아이템 자체의 기본 옵션(무강/무추옵 기준) */
	    private ItemBaseOptionDto item_base_option;

	    /** 잠재능력 보유 여부 플래그 */
	    private String potential_option_flag;

	    /** 에디셔널 잠재 보유 여부 플래그 */
	    private String additional_potential_option_flag;

	    /** 잠재능력 등급 (예: 레전드리) */
	    private String potential_option_grade;

	    /** 에디셔널 잠재 등급 */
	    private String additional_potential_option_grade;

	    /** 잠재능력 1줄 */
	    private String potential_option_1;

	    /** 잠재능력 2줄 */
	    private String potential_option_2;

	    /** 잠재능력 3줄 */
	    private String potential_option_3;

	    /** 에디셔널 잠재 1줄 */
	    private String additional_potential_option_1;

	    /** 에디셔널 잠재 2줄 */
	    private String additional_potential_option_2;

	    /** 에디셔널 잠재 3줄 */
	    private String additional_potential_option_3;

	    /** 장비 레벨 증가(특수 옵션) */
	    private Integer equipment_level_increase;

	    /** 익셉셔널(Exceptional) 강화로 증가한 옵션 */
	    private ItemExceptionalOptionDto item_exceptional_option;

	    /** 추가옵션(놀장/칼로스류 추옵 등) */
	    private ItemAddOptionDto item_add_option;

	    /** 성장 장비 경험치 */
	    private Integer growth_exp;

	    /** 성장 장비 레벨 */
	    private Integer growth_level;

	    /** 주문서 강화 횟수(문자열로 제공됨) */
	    private String scroll_upgrade;

	    /** 가위 사용 가능 횟수 */
	    private String cuttable_count;

	    /** 황금망치 사용 여부 플래그 */
	    private String golden_hammer_flag;

	    /** 주문서 복구(리질리언스) 사용 횟수 */
	    private String scroll_resilience_count;

	    /** 남은 주문서 강화 가능 횟수 */
	    private String scroll_upgradable_count;

	    /** 소울 이름 */
	    private String soul_name;

	    /** 소울 옵션 설명 */
	    private String soul_option;

	    /** 주문서 강화로 붙은 옵션(공/마/HP 등) */
	    private ItemEtcOptionDto item_etc_option;

	    /** 스타포스 수치(문자열로 제공) */
	    private String starforce;

	    /** 스타포스 스크롤 사용 여부 플래그 */
	    private String starforce_scroll_flag;

	    /** 스타포스 강화로 증가한 옵션 */
	    private ItemStarforceOptionDto item_starforce_option;

	    /** 스페셜 링 레벨(해당 아이템이 스페셜 링인 경우) */
	    private Integer special_ring_level;

	    /** 만료 일시(대여/이벤트 등) - ISO-8601 문자열 */
	    private String date_expire;

	    /** 프리스타일(특정 이벤트/플래그) 여부 - API 원문 그대로 보관 */
	    private String freestyle_flag;
	    
	    private int starforceInt;
	
}
