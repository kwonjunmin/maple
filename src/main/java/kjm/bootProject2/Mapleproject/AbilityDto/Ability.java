package kjm.bootProject2.Mapleproject.AbilityDto;

import java.util.List;

import lombok.Data;

@Data
public class Ability {
	
	 private String date; //조회 날짜
	    private String ability_grade; // 어빌리티 등급
	    private List<FinalabilityDto> ability_info; // 어빌리티 옵션 넣어둔 배열

	    private int remain_fame; //캐릭터 보유 명성치
	    private int preset_no; //사용중인 프리셋 숫자

	    private Abilitypreset ability_preset_1;
	    private Abilitypreset ability_preset_2;
	    private Abilitypreset ability_preset_3;
	
}
