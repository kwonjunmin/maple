package kjm.bootProject2.Mapleproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class MapleProjectApplication {
    public static void main(String[] args) {
        SpringApplication.run(MapleProjectApplication.class, args);
    }
}
