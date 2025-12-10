package kjm.bootProject2.Mapleproject.AbilityDto;

import java.util.List;

import lombok.Data;

@Data
public class Abilitypreset {
	
	private String ability_preset_grade;
    private List<FinalabilityDto> ability_info;
	
}
