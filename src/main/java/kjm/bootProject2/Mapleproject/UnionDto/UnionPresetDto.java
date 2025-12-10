package kjm.bootProject2.Mapleproject.UnionDto;

import java.util.List;

import lombok.Data;

@Data
public class UnionPresetDto {
	
	 private List<String> union_raider_stat;
	 private List<String> union_occupied_stat;
	 private List<UnionInnerStatDto> union_inner_stat;
	 private List<UnionBlockDto> union_block;
	
}
