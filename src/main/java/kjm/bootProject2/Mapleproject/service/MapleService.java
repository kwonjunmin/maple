package kjm.bootProject2.Mapleproject.service;

import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.ClassicHttpRequest;
import org.apache.hc.core5.http.HttpEntity;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.apache.hc.core5.http.io.support.ClassicRequestBuilder;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import kjm.bootProject2.Mapleproject.AbilityDto.Ability;
import kjm.bootProject2.Mapleproject.Dto.DojangDto;
import kjm.bootProject2.Mapleproject.Dto.basicInfo;
import kjm.bootProject2.Mapleproject.Dto.characterDtailDto;
import kjm.bootProject2.Mapleproject.Dto.propensity;
import kjm.bootProject2.Mapleproject.SetEffectDto.SetEffectResponseDto;
import kjm.bootProject2.Mapleproject.SkillDto.SkillResponse;
import kjm.bootProject2.Mapleproject.StatDto.FinalstatDto;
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

@Service
public class MapleService {

	private final String API_KEY = "test_0b52f20e698e7d6845914799ed86feaeccd247472e6df41e3b07b6e51d825789efe8d04e6d233bd35cf2fabdeb93fb0d";
	
	
	
	// 메이플 API 캐릭터 이름으로 기본 정보를 조회 기능 메소드
	public characterDtailDto chInfo(String characterName) {
		// 1. 캐릭터 이름으로 캐릭터 식별자 조회
		String ocidResponse = getCharacterOcid(characterName); // json 문자열
		System.out.println(ocidResponse);
		// 1-1 ocidResponse 를 JsonObject로 변환
		JsonObject ocidResponseObj = JsonParser.parseString(ocidResponse).getAsJsonObject();
		// 1-2 key : ocid 를 지정해서 value 반환 (캐릭터 식별자)
		String ocid = ocidResponseObj.get("ocid").getAsString();
		
		// 2. 캐릭터 식별자로 기본정보 조회
		
		String chInfoResponse = getMapleRequest(ocid,"https://open.api.nexon.com/maplestory/v1/character/basic"); // getCharacterInfoBasic(ocid);
		
		// 캐릭터 식별자로 인기도 정보 조회
		String popularityResponse = getMapleRequest(ocid,"https://open.api.nexon.com/maplestory/v1/character/popularity"); //getCharacterpopularity(ocid); // 
		
		// 캐릭터 식별자로 캐릭터 스텟 정보 조회
		String statResponse = getMapleRequest(ocid,"https://open.api.nexon.com/maplestory/v1/character/stat"); //getCharacterstat(ocid);
		
		// 캐릭터 식별자로 캐릭터 하이퍼스텟 정보 조회
		String hyerstatResponse = getMapleRequest(ocid,"https://open.api.nexon.com/maplestory/v1/character/hyper-stat"); //getCharacterhyperstat(ocid);
		
		// 캐릭터 식별자로 캐릭터 성향 정보 조회
		String propensityResponse = getMapleRequest(ocid,"https://open.api.nexon.com/maplestory/v1/character/propensity");
		
		// 캐릭터 식별자로 캐릭터 어빌리티 정보 조회
		String abilityResponse = getMapleRequest(ocid,"https://open.api.nexon.com/maplestory/v1/character/ability");
		
		// 캐릭터 식별자로 캐릭터 착용장비 정보 조회
		String itemResponse = getMapleRequest(ocid,"https://open.api.nexon.com/maplestory/v1/character/item-equipment");
		
		// 캐릭터 식별자로 캐릭터 착용캐시장비 정보 조회
		String cashitemResponse = getMapleRequest(ocid,"https://open.api.nexon.com/maplestory/v1/character/cashitem-equipment");
		
		// 캐릭터 식별자로 캐릭터 장착 심볼 정보 조회
		String simbolResponse = getMapleRequest(ocid,"https://open.api.nexon.com/maplestory/v1/character/symbol-equipment");
		
		// 캐릭터 식별자로 적용 세트효과 정보 조회
		String setResponse = getMapleRequest(ocid,"https://open.api.nexon.com/maplestory/v1/character/set-effect");
		
		// 캐릭터 식별자로 성형 헤어 피부 정보 조회
		String beautyResponse = getMapleRequest(ocid,"https://open.api.nexon.com/maplestory/v1/character/beauty-equipment");
		
		// 캐릭터 식별자로 5차스킬 정보 조회
		String Skill5Response = getSkillinfo5(ocid);
		
		// 캐릭터 식별자로 6차스킬 정보 조회
		String Skill6Response = getSkillinfo6(ocid);
		
		// 캐릭터 식별자로 무릉도장 최대층수 정보 조회
		String dojangResponse = getMapleRequest(ocid,"https://open.api.nexon.com/maplestory/v1/character/dojang");
		
		// 캐릭터 식별자로 유니온 정보 조회
		String UnionResponse = getMapleRequest(ocid,"https://open.api.nexon.com/maplestory/v1/user/union");
		
		// 캐릭터 식별자로 유니온 공격대 정보 조회
		String UnionRaiderResponse = getMapleRequest(ocid,"https://open.api.nexon.com/maplestory/v1/user/union-raider");
		
		// 캐릭터 식별자로 유니온 아티펙트 정보 조회
		String UnionArtifactResponse = getMapleRequest(ocid,"https://open.api.nexon.com/maplestory/v1/user/union-artifact");
		
		
		
		//System.out.println(chInfoResponse);
		//System.out.println(popularityResponse);
		//System.out.println(statResponse);
		//System.out.println(hyerstatResponse);
		//System.out.println(propensityResponse);
		//System.out.println(abilityResponse);
		//System.out.println(itemResponse);
		//System.out.println(cashitemResponse);
		//System.out.println(simbolResponse);
		//System.out.println(setResponse);
		//System.out.println(beautyResponse);
		//System.out.println(Skill5Response);
		//System.out.println(Skill6Response);
		//System.out.println(dojangResponse);
		//System.out.println(UnionResponse);
		//System.out.println(UnionRaiderResponse);
		System.out.println(UnionArtifactResponse);
		
		
		 Gson gson = new Gson();
		 basicInfo basicinfo = gson.fromJson(chInfoResponse, basicInfo.class);
		 popularity popularityinfo = gson.fromJson(popularityResponse, popularity.class);
		 stat statinfo = gson.fromJson(statResponse, stat.class);
		 hyperstat hyperstatinfo = gson.fromJson(hyerstatResponse, hyperstat.class);
		 propensity propensityinfo = gson.fromJson(propensityResponse, propensity.class);
		 Ability abilityinfo = gson.fromJson(abilityResponse, Ability.class);
		 EquipmentResponseDto iteminfo = gson.fromJson(itemResponse, EquipmentResponseDto.class);
		 cashitemDto cashiteminfo = gson.fromJson(cashitemResponse, cashitemDto.class);
		 SymbolDto simbolinfo = gson.fromJson(simbolResponse, SymbolDto.class);
		 SetEffectResponseDto SetEffectinfo = gson.fromJson(setResponse, SetEffectResponseDto.class);
		 BeautyDto beautyinfo = gson.fromJson(beautyResponse, BeautyDto.class);
		 SkillResponse Skill5info =gson.fromJson(Skill5Response, SkillResponse.class);
		 SkillResponse Skill6info =gson.fromJson(Skill6Response, SkillResponse.class);
		 DojangDto dojanginfo = gson.fromJson(dojangResponse, DojangDto.class);
		 UnionDto unioninfo = gson.fromJson(UnionResponse, UnionDto.class);
		 UnionRaiderDto UnionRaiderinfo = gson.fromJson(UnionRaiderResponse, UnionRaiderDto.class);
		 UnionArtifactDto UnionArtifactinfo = gson.fromJson(UnionArtifactResponse, UnionArtifactDto.class);
		 
		 
		 characterDtailDto dto = new characterDtailDto();
		 dto.setBasicinfo(basicinfo);
		 dto.setPopularityinfo(popularityinfo);
		 dto.setStatinfo(statinfo);
		 dto.setHyperstatinfo(hyperstatinfo);
		 dto.setPropensityinfo(propensityinfo);
		 dto.setAbilityinfo(abilityinfo);
		 dto.setIteminfo(iteminfo);
		 dto.setCashiteminfo(cashiteminfo);
		 dto.setSymbolinfo(simbolinfo);
		 dto.setSetEffectinfo(SetEffectinfo);
		 dto.setBeautyinfo(beautyinfo); 
		 dto.setSkill5info(Skill5info != null ? Skill5info.getCharacter_skill() : java.util.Collections.emptyList());// null오류 방지
		 dto.setSkill6info(Skill6info != null ? Skill6info.getCharacter_skill() : java.util.Collections.emptyList());
		 dto.setDojanginfo(dojanginfo);
		 dto.setUnioninfo(unioninfo);
		 dto.setUnionRaiderinfo(UnionRaiderinfo);
		 dto.setUnionArtifactinfo(UnionArtifactinfo);
		 
		 //statinfo 하나씩 뽑아올수있게
		 for (FinalstatDto f : statinfo.getFinal_stat()) {
		        String name = f.getStat_name();
		        String value = f.getStat_value(); 

		        switch (name) {
		            case "최소 스탯공격력": dto.setMinAtk(value); break;
		            case "최대 스탯공격력": dto.setMaxAtk(value); break;
		            case "데미지": dto.setDamage(value); break;
		            case "보스 몬스터 데미지": dto.setBossDamage(value); break;
		            case "최종 데미지": dto.setFinalDamage(value); break;
		            case "방어율 무시": dto.setIgnoreDefense(value); break;
		            case "크리티컬 확률": dto.setCriticalRate(value); break;
		            case "크리티컬 데미지": dto.setCriticalDamage(value); break;
		            case "상태이상 내성": dto.setStatusResistance(value); break;
		            case "스탠스": dto.setStance(value); break;
		            case "방어력": dto.setDefense(value); break;
		            case "이동속도": dto.setMoveSpeed(value); break;
		            case "점프력": dto.setJump(value); break;
		            case "스타포스": dto.setStarForce(value); break;
		            case "아케인포스": dto.setArcaneForce(value); break;
		            case "어센틱포스": dto.setAuthenticForce(value); break;
		            case "STR": dto.setStr(value); break;
		            case "DEX": dto.setDex(value); break;
		            case "INT": dto.setIntel(value); break;
		            case "LUK": dto.setLuk(value); break;
		            case "HP": dto.setHp(value); break;
		            case "MP": dto.setMp(value); break;
		            case "AP 배분 STR": dto.setApStr(value); break;
		            case "AP 배분 DEX": dto.setApDex(value); break;
		            case "AP 배분 INT": dto.setApInt(value); break;
		            case "AP 배분 LUK": dto.setApLuk(value); break;
		            case "AP 배분 HP": dto.setApHp(value); break;
		            case "AP 배분 MP": dto.setApMp(value); break;
		            case "아이템 드롭률": dto.setItemDrop(value); break;
		            case "메소 획득량": dto.setMesoDrop(value); break;
		            case "버프 지속시간": dto.setBuffDuration(value); break;
		            case "공격 속도": dto.setAtkSpeed(value); break;
		            case "일반 몬스터 데미지": dto.setNormalMonsterDamage(value); break;
		            case "재사용 대기시간 감소 (초)": dto.setCooldownReduceSec(value); break;
		            case "재사용 대기시간 감소 (%)": dto.setCooldownReducePercent(value); break;
		            case "재사용 대기시간 미적용": dto.setCooldownIgnore(value); break;
		            case "속성 내성 무시": dto.setElementResistIgnore(value); break;
		            case "상태이상 추가 데미지": dto.setAbnormalDamage(value); break;
		            case "무기 숙련도": dto.setWeaponMastery(value); break;
		            case "추가 경험치 획득": dto.setBonusExp(value); break;
		            case "공격력": dto.setAtk(value); break;
		            case "마력": dto.setMagic(value); break;
		            case "전투력": dto.setCombatPower(value); break;
		            case "소환수 지속시간 증가": dto.setSummonDuration(value); break;
		        }
		    }
		
		 return dto;
		
		
	}

	
	public characterDtailDto chInfoAndUnion(String characterName) { // 유니온 페이지
		// 1. 캐릭터 이름으로 캐릭터 식별자 조회
				String ocidResponse = getCharacterOcid(characterName); // json 문자열
				System.out.println(ocidResponse);
				// 1-1 ocidResponse 를 JsonObject로 변환
				JsonObject ocidResponseObj = JsonParser.parseString(ocidResponse).getAsJsonObject();
				// 1-2 key : ocid 를 지정해서 value 반환 (캐릭터 식별자)
				String ocid = ocidResponseObj.get("ocid").getAsString();
				
				// 2. 캐릭터 식별자로 기본정보 조회
				
				String chInfoResponse = getMapleRequest(ocid,"https://open.api.nexon.com/maplestory/v1/character/basic"); // getCharacterInfoBasic(ocid);
				
				// 캐릭터 식별자로 인기도 정보 조회
				String popularityResponse = getMapleRequest(ocid,"https://open.api.nexon.com/maplestory/v1/character/popularity"); //getCharacterpopularity(ocid); // 
				
				// 캐릭터 식별자로 캐릭터 스텟 정보 조회
				String statResponse = getMapleRequest(ocid,"https://open.api.nexon.com/maplestory/v1/character/stat"); //getCharacterstat(ocid);
				
				// 캐릭터 식별자로 무릉도장 최대층수 정보 조회
				String dojangResponse = getMapleRequest(ocid,"https://open.api.nexon.com/maplestory/v1/character/dojang");
				
				// 캐릭터 식별자로 유니온 정보 조회
				String UnionResponse = getMapleRequest(ocid,"https://open.api.nexon.com/maplestory/v1/user/union");
				
				// 캐릭터 식별자로 유니온 공격대 정보 조회
				String UnionRaiderResponse = getMapleRequest(ocid,"https://open.api.nexon.com/maplestory/v1/user/union-raider");
				
				// 캐릭터 식별자로 유니온 아티펙트 정보 조회
				String UnionArtifactResponse = getMapleRequest(ocid,"https://open.api.nexon.com/maplestory/v1/user/union-artifact");
				
				 Gson gson = new Gson();
				 basicInfo basicinfo = gson.fromJson(chInfoResponse, basicInfo.class);
				 popularity popularityinfo = gson.fromJson(popularityResponse, popularity.class);
				 stat statinfo = gson.fromJson(statResponse, stat.class);
				 DojangDto dojanginfo = gson.fromJson(dojangResponse, DojangDto.class);
				 UnionDto unioninfo = gson.fromJson(UnionResponse, UnionDto.class);
				 UnionRaiderDto UnionRaiderinfo = gson.fromJson(UnionRaiderResponse, UnionRaiderDto.class);
				 UnionArtifactDto UnionArtifactinfo = gson.fromJson(UnionArtifactResponse, UnionArtifactDto.class);
				 
				 
				 characterDtailDto dto = new characterDtailDto();
				 dto.setBasicinfo(basicinfo);
				 dto.setPopularityinfo(popularityinfo);
				 dto.setStatinfo(statinfo);
				 dto.setDojanginfo(dojanginfo);
				 dto.setUnioninfo(unioninfo);
				 dto.setUnionRaiderinfo(UnionRaiderinfo);
				 dto.setUnionArtifactinfo(UnionArtifactinfo);
				 
				 //statinfo 하나씩 뽑아올수있게
				 for (FinalstatDto f : statinfo.getFinal_stat()) {
				        String name = f.getStat_name();
				        String value = f.getStat_value(); 

				        switch (name) {
				            case "최소 스탯공격력": dto.setMinAtk(value); break;
				            case "최대 스탯공격력": dto.setMaxAtk(value); break;
				            case "데미지": dto.setDamage(value); break;
				            case "보스 몬스터 데미지": dto.setBossDamage(value); break;
				            case "최종 데미지": dto.setFinalDamage(value); break;
				            case "방어율 무시": dto.setIgnoreDefense(value); break;
				            case "크리티컬 확률": dto.setCriticalRate(value); break;
				            case "크리티컬 데미지": dto.setCriticalDamage(value); break;
				            case "상태이상 내성": dto.setStatusResistance(value); break;
				            case "스탠스": dto.setStance(value); break;
				            case "방어력": dto.setDefense(value); break;
				            case "이동속도": dto.setMoveSpeed(value); break;
				            case "점프력": dto.setJump(value); break;
				            case "스타포스": dto.setStarForce(value); break;
				            case "아케인포스": dto.setArcaneForce(value); break;
				            case "어센틱포스": dto.setAuthenticForce(value); break;
				            case "STR": dto.setStr(value); break;
				            case "DEX": dto.setDex(value); break;
				            case "INT": dto.setIntel(value); break;
				            case "LUK": dto.setLuk(value); break;
				            case "HP": dto.setHp(value); break;
				            case "MP": dto.setMp(value); break;
				            case "AP 배분 STR": dto.setApStr(value); break;
				            case "AP 배분 DEX": dto.setApDex(value); break;
				            case "AP 배분 INT": dto.setApInt(value); break;
				            case "AP 배분 LUK": dto.setApLuk(value); break;
				            case "AP 배분 HP": dto.setApHp(value); break;
				            case "AP 배분 MP": dto.setApMp(value); break;
				            case "아이템 드롭률": dto.setItemDrop(value); break;
				            case "메소 획득량": dto.setMesoDrop(value); break;
				            case "버프 지속시간": dto.setBuffDuration(value); break;
				            case "공격 속도": dto.setAtkSpeed(value); break;
				            case "일반 몬스터 데미지": dto.setNormalMonsterDamage(value); break;
				            case "재사용 대기시간 감소 (초)": dto.setCooldownReduceSec(value); break;
				            case "재사용 대기시간 감소 (%)": dto.setCooldownReducePercent(value); break;
				            case "재사용 대기시간 미적용": dto.setCooldownIgnore(value); break;
				            case "속성 내성 무시": dto.setElementResistIgnore(value); break;
				            case "상태이상 추가 데미지": dto.setAbnormalDamage(value); break;
				            case "무기 숙련도": dto.setWeaponMastery(value); break;
				            case "추가 경험치 획득": dto.setBonusExp(value); break;
				            case "공격력": dto.setAtk(value); break;
				            case "마력": dto.setMagic(value); break;
				            case "전투력": dto.setCombatPower(value); break;
				            case "소환수 지속시간 증가": dto.setSummonDuration(value); break;
				        }
				    }
				
		return dto;
	}
	
	
	
	
	
	
	private String getMapleRequest(String ocid, String requestURL ) {// ocid로 캐릭터 정보 조회
		// HttpClient get 요청 예제 코드
		try (CloseableHttpClient httpclient = HttpClients.createDefault()) {
			ClassicHttpRequest httpGet = ClassicRequestBuilder.get(requestURL)
					.addParameter("ocid", ocid)
					.build();
			
			httpGet.addHeader("x-nxopen-api-key", API_KEY);
			
			String data = httpclient.execute(httpGet, response -> {
				System.out.println(response.getCode() + " " + response.getReasonPhrase());
				final HttpEntity entity1 = response.getEntity();
				String responseData = EntityUtils.toString(entity1);
				EntityUtils.consume(entity1);
				return responseData;
			});
			return data;
		} catch (Exception e) {
			return null;
		}
	}
	
	 
	private String getCharacterOcid(String characterName) {
		// HttpClient get 요청 예제 코드
		try (CloseableHttpClient httpclient = HttpClients.createDefault()) {
			ClassicHttpRequest httpGet = ClassicRequestBuilder.get("https://open.api.nexon.com/maplestory/v1/id")
					.addParameter("character_name", characterName)
					.build();
			
			httpGet.addHeader("x-nxopen-api-key", "test_0b52f20e698e7d6845914799ed86feaeccd247472e6df41e3b07b6e51d825789efe8d04e6d233bd35cf2fabdeb93fb0d");
			
			String data = httpclient.execute(httpGet, response -> {
				System.out.println(response.getCode() + " " + response.getReasonPhrase());
				final HttpEntity entity1 = response.getEntity();
				String responseData = EntityUtils.toString(entity1);
				EntityUtils.consume(entity1);
				return responseData;
			});
			return data;
		} catch (Exception e) {
			return null;
		}
	}
	
	private String getSkillinfo5(String ocid) {// ocid로 캐릭터 5차스킬 정보 조회
		// HttpClient get 요청 예제 코드
		try (CloseableHttpClient httpclient = HttpClients.createDefault()) {
			ClassicHttpRequest httpGet = ClassicRequestBuilder.get("https://open.api.nexon.com/maplestory/v1/character/skill")
					.addParameter("ocid", ocid)
					.addParameter("character_skill_grade", "5")
					.build();
			
			httpGet.addHeader("x-nxopen-api-key", "test_0b52f20e698e7d6845914799ed86feaeccd247472e6df41e3b07b6e51d825789efe8d04e6d233bd35cf2fabdeb93fb0d");
			
			String data = httpclient.execute(httpGet, response -> {
				System.out.println(response.getCode() + " " + response.getReasonPhrase());
				final HttpEntity entity1 = response.getEntity();
				String responseData = EntityUtils.toString(entity1);
				EntityUtils.consume(entity1);
				return responseData;
			});
			return data;
		} catch (Exception e) {
			return null;
		}
	}
	
	private String getSkillinfo6(String ocid) {// ocid로 캐릭터 6차스킬 정보 조회
		// HttpClient get 요청 예제 코드
		try (CloseableHttpClient httpclient = HttpClients.createDefault()) {
			ClassicHttpRequest httpGet = ClassicRequestBuilder.get("https://open.api.nexon.com/maplestory/v1/character/skill")
					.addParameter("ocid", ocid)
					.addParameter("character_skill_grade", "6")
					.build();
			
			httpGet.addHeader("x-nxopen-api-key", "test_0b52f20e698e7d6845914799ed86feaeccd247472e6df41e3b07b6e51d825789efe8d04e6d233bd35cf2fabdeb93fb0d");
			
			String data = httpclient.execute(httpGet, response -> {
				System.out.println(response.getCode() + " " + response.getReasonPhrase());
				final HttpEntity entity1 = response.getEntity();
				String responseData = EntityUtils.toString(entity1);
				EntityUtils.consume(entity1);
				return responseData;
			});
			return data;
		} catch (Exception e) {
			return null;
		}
	}






	

	
}
