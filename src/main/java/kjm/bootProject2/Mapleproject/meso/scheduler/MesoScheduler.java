package kjm.bootProject2.Mapleproject.meso.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import kjm.bootProject2.Mapleproject.meso.Service.MesoCrawlerService;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class MesoScheduler {

    private final MesoCrawlerService crawler;

    // 매일 새벽 3시 실행
    @Scheduled(cron = "0 0 3 * * *")
    public void run() {
        System.out.println("메소 시세 자동 크롤링 실행...");
        crawler.crawlMeso();
    }
}