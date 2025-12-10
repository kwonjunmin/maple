package kjm.bootProject2.Mapleproject.StatDto;

import java.util.List;

import lombok.Data;

@Data
public class stat { // 캐릭터 스텟 정보 1차로 받아오는 dto
	
	private String date;
    private String character_class;
    private List<FinalstatDto> final_stat;
    private int remain_ap;
	
	
	
}
