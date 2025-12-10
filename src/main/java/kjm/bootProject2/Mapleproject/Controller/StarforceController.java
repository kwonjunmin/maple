package kjm.bootProject2.Mapleproject.Controller;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Map;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;

import kjm.bootProject2.Mapleproject.StarforceHistoryDto.StarforceHistoryDto;
import kjm.bootProject2.Mapleproject.service.StarforceService;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class StarforceController {

    private final StarforceService starforceService;

    // 🔵 1. 로그인 버튼 클릭 → 넥슨 로그인 페이지로 이동
    @GetMapping("/login")
    public String redirectToLogin() throws UnsupportedEncodingException {
        // ⚠️ 여기에 너의 CLIENT_ID, REDIRECT_URI 넣기
        String clientId = "test_0b52f20e698e7d6845914799ed86feaeccd247472e6df41e3b07b6e51d825789efe8d04e6d233bd35cf2fabdeb93fb0d"; // 예: test_1234567890abcdef
        String redirectUri = "http://localhost:8090/auth/callback";
        String url = "https://openid.nexon.com/pages/login?client_id=" + clientId
                + "&redirect_uri=" +  URLEncoder.encode(redirectUri, "UTF-8")
                + "&response_type=code";
        return "redirect:" + url;
    }
    
    /*
     * https://openid.nexon.com/pages/login?
     * client_id=56c8b7aa-f4ae-4eef-96ba-cf4e2ec4cf95
     * &scope=maplestory.characterlist%2Cmaplestory.starforce%2Cmaplestory.potential%2Cmaplestory.cube
     * &state=maple-aHR0cHM6Ly9tYXBsZS5nZy8vcmVkaXJlY3Q%2FcmVkaXJlY3Q9L2hpc3Rvcnkvc3RhcmZvcmNl
     * &redirect_uri=https%3A%2F%2Fdak.gg%2Fauth%2Fnexon%2Fcallback
     * &response_type=code
     * 
     * */

    // 🔵 2. 로그인 후 리다이렉트 → Access Token 요청
    @GetMapping("/auth/callback")
    public String callback(@RequestParam("code") String code, Model model) {
        String tokenUrl = "https://openapi.nexon.com/oauth2/token";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
        params.add("grant_type", "authorization_code");
        params.add("client_id", "test_0b52f20e698e7d6845914799ed86feaeccd247472e6df41e3b07b6e51d825789efe8d04e6d233bd35cf2fabdeb93fb0d");
        params.add("client_secret", "⚠️YOUR_CLIENT_SECRET"); // 반드시 추가
        params.add("code", code);
        params.add("redirect_uri", "http://localhost:8090/auth/callback");

        RestTemplate restTemplate = new RestTemplate();
        HttpEntity<MultiValueMap<String, String>> entity = new HttpEntity<>(params, headers);
        ResponseEntity<Map> response = restTemplate.exchange(tokenUrl, HttpMethod.POST, entity, Map.class);

        String accessToken = (String) response.getBody().get("access_token");

        // 모델에 Access Token 저장
        model.addAttribute("accessToken", accessToken);

        // 로그인 완료 후 스타포스 기록 바로 가져오기
        StarforceHistoryDto starData = starforceService.getStarforceHistory(accessToken, 20);
        model.addAttribute("starInfo", starData);

        return "home"; // home.html 내의 스타포스 섹션으로 복귀
    }

    // 🔵 3. 토큰 보유 상태에서 스타포스 데이터 새로고침 시
    @GetMapping("/starforce")
    public String showStarforce(@RequestParam("accessToken") String token, Model model) {
        StarforceHistoryDto starData = starforceService.getStarforceHistory(token, 20);
        model.addAttribute("starInfo", starData);
        model.addAttribute("accessToken", token);
        return "home";
    }
}
