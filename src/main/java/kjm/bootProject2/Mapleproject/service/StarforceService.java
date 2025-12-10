package kjm.bootProject2.Mapleproject.service;


import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import kjm.bootProject2.Mapleproject.StarforceHistoryDto.StarforceHistoryDto;

@Service
public class StarforceService {

    // ⚠️ 여기에 너의 NEXON API KEY 넣기
    private static final String API_KEY = "test_0b52f20e698e7d6845914799ed86feaeccd247472e6df41e3b07b6e51d825789efe8d04e6d233bd35cf2fabdeb93fb0d";

    public StarforceHistoryDto getStarforceHistory(String accessToken, int count) {
        String url = "https://open.api.nexon.com/maplestory/v1/history/starforce?count=" + count;

        HttpHeaders headers = new HttpHeaders();
        headers.set("x-nxopen-api-key", API_KEY);
        headers.set("Authorization", "Bearer " + accessToken);

        RestTemplate restTemplate = new RestTemplate();
        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<StarforceHistoryDto> response =
                restTemplate.exchange(url, HttpMethod.GET, entity, StarforceHistoryDto.class);

        return response.getBody();
    }
}
