package kjm.bootProject2.Mapleproject.UnionDto;

import lombok.Data;

@Data
public class UnionDto {
	private String date;
	
	private int union_level; // 유니온 레벨
	
	private String union_grade; // 유니온 등급
	
	private int union_artifact_level; // 아티펙트 레벨
	
	private int union_artifact_exp; //아티펙트 경험치
	
	private int union_artifact_point; //아티펙트 포인트
	
	
}


/*
	  "date": "2023-12-21T00:00+09:00",
	  "union_level": 0,
	  "union_grade": "string",
	  "union_artifact_level": 0,
	  "union_artifact_exp": 0,
	  "union_artifact_point": 0
	*/