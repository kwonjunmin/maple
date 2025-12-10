package kjm.bootProject2.Mapleproject.UnionDto;

import java.util.List;

import lombok.Data;

@Data
public class UnionRaiderDto {
	
	 private String date;  // null 또는 ISO-8601 문자열

	    private List<String> union_raider_stat;
	    private List<String> union_occupied_stat;
	    private List<UnionInnerStatDto> union_inner_stat;
	    private List<UnionBlockDto> union_block;

	    private int use_preset_no;

	    private UnionPresetDto union_raider_preset_1;
	    private UnionPresetDto union_raider_preset_2;
	    private UnionPresetDto union_raider_preset_3;
	    private UnionPresetDto union_raider_preset_4;
	    private UnionPresetDto union_raider_preset_5;
	
}
