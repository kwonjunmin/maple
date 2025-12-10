package kjm.bootProject2.Mapleproject.itemDto;

import java.util.List;

import lombok.Data;

@Data
public class EquipmentResponseDto { //최상위
	
	 private String date;
	    private String character_gender;
	    private String character_class;
	    private int preset_no;

	    private List<ItemEquipmentDto> item_equipment;
	    private List<ItemEquipmentDto> item_equipment_preset_1;
	    private List<ItemEquipmentDto> item_equipment_preset_2;
	    private List<ItemEquipmentDto> item_equipment_preset_3;

	    private TitleDto title;
	    private MedalShapeDto medal_shape;

	    private List<ItemEquipmentDto> dragon_equipment;
	    private List<ItemEquipmentDto> mechanic_equipment;
	
	
}
