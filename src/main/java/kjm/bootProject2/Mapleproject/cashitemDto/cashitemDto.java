package kjm.bootProject2.Mapleproject.cashitemDto;

import java.util.List;

import lombok.Data;

@Data
public class cashitemDto {

	private String date;
	private String character_gender;
	private String character_class;
	private String character_look_mode;
	private int preset_no;

	// 기본 캐시 장비
	private List<cashitem> cash_item_equipment_base;

	// 프리셋
	private List<cashitem> cash_item_equipment_preset_1;
	private List<cashitem> cash_item_equipment_preset_2;
	private List<cashitem> cash_item_equipment_preset_3;

	// 추가 캐시 장비
	private List<cashitem> additional_cash_item_equipment_base;
	private List<cashitem> additional_cash_item_equipment_preset_1;
	private List<cashitem> additional_cash_item_equipment_preset_2;
	private List<cashitem> additional_cash_item_equipment_preset_3;
}
