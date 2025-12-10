package kjm.bootProject2.Mapleproject.UnionDto;

import lombok.Data;

@Data
public class UnionArtifactEffectDto {
	
	  /** API 필드: "name" — 효과 이름 (예: "보스 데미지 증가") */
    private String name;

    /** API 필드: "level" — 효과 레벨 */
    private int level;
	
}
