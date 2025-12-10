package kjm.bootProject2.Mapleproject.SetEffectDto;

import java.util.List;

import lombok.Data;

@Data
public class SetEffectDto {
	
	private String set_name;
	
	private int total_set_count;
	
	private List<SetOptionDto> set_effect_info;
	
	private List<SetOptionDto> set_option_full;
	
}
 