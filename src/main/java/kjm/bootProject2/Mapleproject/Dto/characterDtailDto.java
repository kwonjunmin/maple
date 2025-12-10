package kjm.bootProject2.Mapleproject.Dto;

import java.util.List;

import kjm.bootProject2.Mapleproject.AbilityDto.Ability;
import kjm.bootProject2.Mapleproject.SetEffectDto.SetEffectResponseDto;
import kjm.bootProject2.Mapleproject.SkillDto.SkillDto;
import kjm.bootProject2.Mapleproject.StatDto.stat;
import kjm.bootProject2.Mapleproject.SymbolDto.SymbolDto;
import kjm.bootProject2.Mapleproject.UnionDto.UnionArtifactDto;
import kjm.bootProject2.Mapleproject.UnionDto.UnionDto;
import kjm.bootProject2.Mapleproject.UnionDto.UnionRaiderDto;
import kjm.bootProject2.Mapleproject.beautyDto.BeautyDto;
import kjm.bootProject2.Mapleproject.cashitemDto.cashitemDto;
import kjm.bootProject2.Mapleproject.hyperstat.hyperstat;
import kjm.bootProject2.Mapleproject.itemDto.EquipmentResponseDto;
import kjm.bootProject2.Mapleproject.popularity.popularity;
import lombok.Data;

@Data
public class characterDtailDto {
	
	private basicInfo basicinfo; //캐릭터 기본정보
	
	private popularity popularityinfo; // 캐릭터 인기도
	
	private stat statinfo; //캐릭터 스텟정보
	
	private hyperstat hyperstatinfo; // 캐릭터 하이퍼스텟 정보
	
	private propensity propensityinfo; // 캐릭터 성향 레벨 정보
	
	private Ability abilityinfo; // 캐릭터 어빌리티 정보
	
	private EquipmentResponseDto iteminfo; // 캐릭터 장비 정보
	
	private cashitemDto cashiteminfo; // 캐릭터 캐시아이템 정보
	
	private SymbolDto symbolinfo; // 캐릭터 장착 심볼 정보
	
	private SetEffectResponseDto setEffectinfo; // 캐릭터 적용 세트효과 정보
	
	private BeautyDto beautyinfo; // 캐릭터 성형 헤어 피부 정보
	
	private List<SkillDto> Skill5info; // 캐릭터 5차스킬 정보
	
	private List<SkillDto> Skill6info; // 캐릭터 6차스킬 정보
	
	private DojangDto dojanginfo; // 캐릭터 무릉도장 최고기록 정보
	
	private UnionDto Unioninfo; // 캐릭터 유니온 정보
	
	private UnionRaiderDto UnionRaiderinfo; // 캐릭터 유니온 공격대 정보
	
	private UnionArtifactDto UnionArtifactinfo; // 캐릭터 유니온 아티펙트 정보
	
	// 캐릭터 상세스텟 
	private String minAtk;               // 최소 스탯공격력
    private String maxAtk;               // 최대 스탯공격력
    private String damage;               // 데미지
    private String bossDamage;           // 보스 몬스터 데미지
    private String finalDamage;          // 최종 데미지
    private String ignoreDefense;        // 방어율 무시
    private String criticalRate;         // 크리티컬 확률
    private String criticalDamage;       // 크리티컬 데미지
    private String statusResistance;     // 상태이상 내성
    private String stance;               // 스탠스
    private String defense;              // 방어력
    private String moveSpeed;            // 이동속도
    private String jump;                 // 점프력
    private String starForce;            // 스타포스
    private String arcaneForce;          // 아케인포스
    private String authenticForce;       // 어센틱포스
    private String str;                  // STR
    private String dex;                  // DEX
    private String intel;                // INT
    private String luk;                  // LUK
    private String hp;                   // HP
    private String mp;                   // MP
    private String apStr;                // AP 배분 STR
    private String apDex;                // AP 배분 DEX
    private String apInt;                // AP 배분 INT
    private String apLuk;                // AP 배분 LUK
    private String apHp;                 // AP 배분 HP
    private String apMp;                 // AP 배분 MP
    private String itemDrop;             // 아이템 드롭률
    private String mesoDrop;             // 메소 획득량
    private String buffDuration;         // 버프 지속시간
    private String atkSpeed;             // 공격 속도
    private String normalMonsterDamage;  // 일반 몬스터 데미지
    private String cooldownReduceSec;    // 재사용 대기시간 감소 (초)
    private String cooldownReducePercent;// 재사용 대기시간 감소 (%)
    private String cooldownIgnore;       // 재사용 대기시간 미적용
    private String elementResistIgnore;  // 속성 내성 무시
    private String abnormalDamage;       // 상태이상 추가 데미지
    private String weaponMastery;        // 무기 숙련도
    private String bonusExp;             // 추가 경험치 획득
    private String atk;                  // 공격력
    private String magic;                // 마력
    private String combatPower;          // 전투력
    private String summonDuration;       // 소환수 지속시간 증가
	
}
