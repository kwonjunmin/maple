package kjm.bootProject2.Mapleproject.UnionDto;

import lombok.Data;

@Data
public class UnionArtifactCrystalDto {
	
	 /** API 필드: "name" — 크리스탈 이름 (예: "크리스탈 : 자쿰") */
    private String name;

    /** API 필드: "validity_flag" — 유효 여부 (0: 유효, 1: 만료) */
    private String validity_flag;

    /** API 필드: "date_expire" — 만료 일시 (예: 2025-11-21T14:06+09:00) */
    private String date_expire;

    /** API 필드: "level" — 크리스탈 강화 레벨 */
    private int level;

    /** API 필드: "crystal_option_name_1" — 첫 번째 옵션 이름 */
    private String crystal_option_name_1;

    /** API 필드: "crystal_option_name_2" — 두 번째 옵션 이름 */
    private String crystal_option_name_2;

    /** API 필드: "crystal_option_name_3" — 세 번째 옵션 이름 */
    private String crystal_option_name_3;
	
}
