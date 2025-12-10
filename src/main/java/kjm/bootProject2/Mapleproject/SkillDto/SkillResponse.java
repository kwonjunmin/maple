package kjm.bootProject2.Mapleproject.SkillDto;

import java.util.List;

import lombok.Data;

@Data
public class SkillResponse {
	
	private String date;
	  private String character_class;
	  private String character_skill_grade; // "5" or "6"
	  private List<SkillDto> character_skill;
	
}
