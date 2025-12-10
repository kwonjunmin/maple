package kjm.bootProject2.Mapleproject.UnionDto;

import java.util.List;

import lombok.Data;

@Data
public class UnionArtifactDto {
	
	   /** API 필드: "date" — 데이터 기준 날짜 */
    private String date;

    /** API 필드: "union_artifact_effect" — 전체 아티팩트 효과 목록 */
    private List<UnionArtifactEffectDto> union_artifact_effect;

    /** API 필드: "union_artifact_crystal" — 등록된 크리스탈 목록 */
    private List<UnionArtifactCrystalDto> union_artifact_crystal;

    /** API 필드: "union_artifact_remain_ap" — 남은 아티팩트 포인트(AP) */
    private int union_artifact_remain_ap;
	
}
