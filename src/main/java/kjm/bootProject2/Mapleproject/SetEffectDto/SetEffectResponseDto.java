package kjm.bootProject2.Mapleproject.SetEffectDto;

import java.util.List;

import lombok.Data;

@Data
public class SetEffectResponseDto {
	
	private String date;
	
	private List<SetEffectDto> set_effect;
	
}
