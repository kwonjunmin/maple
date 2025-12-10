package kjm.bootProject2.Mapleproject.Dto;

import lombok.Data;

@Data
public class DojangDto {
	
	private String data; //조회날짜
	
	private String character_class; //캐릭터 직업
	
	private String world_name; // 서버이름
	
	private int dojang_best_floor; //무릉도장 최고층수
	
	private String date_dojang_recode; //무릉 기록 날짜
	
	private int dojang_best_time; //최고 기록 시간
	
	
}
