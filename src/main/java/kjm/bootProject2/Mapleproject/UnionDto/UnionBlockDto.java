package kjm.bootProject2.Mapleproject.UnionDto;

import java.util.List;

import lombok.Data;

@Data
public class UnionBlockDto {
	
	 private String block_type;      // 전사/마법사/궁수/도적/해적/하이브리드/메이플 M 캐릭터
	 private String block_class;     // 아크/루미너스 등
	 private String block_level;     // JSON이 문자열이므로 String 권장
	 private UnionPointDto block_control_point;   // {x,y}
	 private List<UnionPointDto> block_position;  // [{x,y}, ...]
	
}
