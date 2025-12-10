package kjm.bootProject2.Mapleproject.Dto;

import lombok.Data;

@Data
public class basicInfo {

	    private String date;
	    private String character_name; // 닉네임
	    private String world_name;	   // 서버이름
	    private String character_gender;	//성별
	    private String character_class;		//직업
	    private String character_class_level;	//  n차 전직

	    // 랭킹 계산용
	    private int character_level; //레벨
	    private long character_exp;	 //경험치
	    private double character_exp_rate;	// 경험치 퍼센트
	    // 랭킹 계산용

	    private String character_guild_name; //길드이름
	    private String character_image;	//캐릭터 사진
	    private String character_date_create; //생성일
	    private String access_flag;           // 접속여부 
	    private String liberation_quest_clear_flag; //해방퀘스트 클리어 여부 true:클리어 false:미완료
	    private String liberation_quest_clear;    // 정확히 모르겠음 해방 상황? 인듯 1차해방 했으니 1인것같
	}

	
	

