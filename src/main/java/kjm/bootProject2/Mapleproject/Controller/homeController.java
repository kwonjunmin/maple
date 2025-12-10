package kjm.bootProject2.Mapleproject.Controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import kjm.bootProject2.Mapleproject.Dto.characterDtailDto;
import kjm.bootProject2.Mapleproject.meso.Service.MesoService;
import kjm.bootProject2.Mapleproject.service.MapleService;

@Controller
public class homeController {
	
	@Autowired
	private MapleService mapleService;
	
	@Autowired
	private MesoService mesoService;
	
	//랭킹서비스 선언
	
	
	@GetMapping("/")
	public String home(Model model) {
	    return "home";
	}
	
	@GetMapping("/findch")
	public String findch(
	        @RequestParam("characterName") String characterName,
	        @RequestParam(value="server", required=false) String serverParam,
	        Model model
	) {
		   // ⭐ A) 검색창 비어있으면 메인으로
	    if (characterName == null || characterName.trim().isEmpty()) {
	        return "redirect:/";
	    }

	    characterDtailDto info = null;

	    try {
	        // ⭐ B) 캐릭터 정보 조회
	        info = mapleService.chInfo(characterName);

	        // 조회 결과가 null → 존재하지 않는 캐릭터
	        if (info == null) {
	            return "redirect:/";
	        }

	    } catch (Exception e) {
	        // API 오류, 파싱 오류 등 모든 오류 → 메인으로
	        return "redirect:/";
	    }

	    // ⭐ C) 스타포스 숫자 변환
	    info.getIteminfo().getItem_equipment().forEach(item -> {
	        int sfInt = 0;
	        try {
	            if (item.getStarforce() != null && !item.getStarforce().isEmpty()) {
	                sfInt = Integer.parseInt(item.getStarforce());
	            }
	        } catch (NumberFormatException e) {
	            sfInt = 0;
	        }
	        item.setStarforceInt(sfInt);
	    });

	    // ⭐ D) 캐릭터 DTO 모델 전달
	    model.addAttribute("character", info);
	    
	 // ⭐ 검색하면 랭킹 숨기기
	    model.addAttribute("rankingList", null);

	    // ⭐ E) 유니온 JSON 전달
	    String unionRaiderJson = new com.google.gson.Gson().toJson(info.getUnionRaiderinfo());
	    model.addAttribute("unionRaiderJson", unionRaiderJson);

	    // ⭐ F) 서버 결정
	    String serverName;

	    if (serverParam != null && !serverParam.isBlank()) {
	        serverName = serverParam;
	    } else {
	        try {
	            serverName = info.getBasicinfo().getWorld_name();
	        } catch (Exception e) {
	            serverName = "스카니아";
	        }
	    }
	    model.addAttribute("serverName", serverName);

	    // ⭐ G) 메소 시세 데이터 넣기
	    model.addAttribute("autoList", mesoService.getAutoData(serverName));
	    model.addAttribute("manualList", mesoService.getManualData(serverName));
	    

	    // ⭐ H) 정상 렌더링
	    return "characterInfo";
	}
	
	@GetMapping("/findchUnion")
	public String findchUnion( @RequestParam("characterName") String characterName , Model model) {
		// 캐릭터 기본 정보 조회
		characterDtailDto info = mapleService.chInfoAndUnion(characterName);
		// 캐릭터 기본 정보를 model에 저장
		model.addAttribute("character",info);
		// ★ 유니온 공격대 JSON 문자열로 추가 (Gson 사용)
	    String unionRaiderJson = new com.google.gson.Gson().toJson(info.getUnionRaiderinfo());
	    model.addAttribute("unionRaiderJson", unionRaiderJson);
	    
		return "home";
	}
	
	@GetMapping("/meso/data")
	@ResponseBody
	public Map<String, Object> getMesoData(@RequestParam("server") String server) {

	    Map<String, Object> map = new HashMap<>();
	    map.put("auto", mesoService.getAutoData(server));
	    map.put("manual", mesoService.getManualData(server));

	    return map;
	}
	
	
	
}
