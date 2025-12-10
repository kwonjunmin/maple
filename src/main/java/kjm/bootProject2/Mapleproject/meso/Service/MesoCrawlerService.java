package kjm.bootProject2.Mapleproject.meso.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import kjm.bootProject2.Mapleproject.meso.entity.MesoMarketAuto;
import kjm.bootProject2.Mapleproject.meso.repository.MesoMarketAutoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MesoCrawlerService {

    private final MesoMarketAutoRepository autoRepo;

    // 🔥 실제 크롤링하는 사이트 URL 넣어야함
    private static final String CRAWL_URL = "https://trade.itemmania.com/sell/list.html?search_game=138";

    public void crawlMeso() {

        try {
            Document doc = Jsoup.connect(CRAWL_URL).get();

            // 서버 목록
            List<String> servers = List.of("루나","RED","노바","에오스","헬리오스","베라","스카니아","아케인","엘리시움","오로라","유니온","이노시스","제니스","크로아");

            List<MesoMarketAuto> resultList = new ArrayList<>();

            for (String server : servers) {

                // 1) 서버명에 해당하는 <a data-title="서버명"> 요소 찾기
                Element serverEl = doc.selectFirst("a[data-title=\"" + server + "\"]");

                if (serverEl == null) continue;

                // 2) 해당 서버 게시물의 '루트 div' 찾기 (부모의 부모)
                //    서버 이름 a 태그 주변 구조는 div > a
                Element itemRoot = serverEl.parent().parent();

                // 3) 가격 정보 가져오기
                Element priceEl = itemRoot.selectFirst("div.col.price > span");

                if (priceEl == null) continue;

                // ex) "1억당 1,750원" → "1750"
                String priceText = priceEl.text(); // "1억당 1,750원"

                // 숫자만 추출
                String numeric = priceText.replaceAll("[^0-9]", ""); // "1750"

                long mesoPrice = Long.parseLong(numeric);

                // 4) 저장 객체 생성
                MesoMarketAuto r = new MesoMarketAuto();
                r.setRecordDate(LocalDate.now().toString());
                r.setServerName(server);
                r.setMesoPrice(mesoPrice);

                resultList.add(r);
            }

            autoRepo.saveAll(resultList);

            System.out.println("자동 메소 크롤링 완료: " + resultList.size());

        } catch (Exception e) {
            System.out.println("크롤링 오류: " + e.getMessage());
        }
    }
    
    @Scheduled(cron = "0 0 1 * * *")  
    public void autoRun() {
        crawlMeso();
        System.out.println("📌 자동 메소 크롤링 완료됨");
    }
}