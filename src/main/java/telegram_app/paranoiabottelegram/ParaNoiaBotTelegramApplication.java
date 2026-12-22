package telegram_app.paranoiabottelegram;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ParaNoiaBotTelegramApplication {

    public static void main(String[] args) {
        SpringApplication.run(ParaNoiaBotTelegramApplication.class, args);
    }

}
