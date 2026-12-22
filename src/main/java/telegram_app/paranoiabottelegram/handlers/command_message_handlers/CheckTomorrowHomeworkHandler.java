package telegram_app.paranoiabottelegram.handlers.command_message_handlers;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.message.Message;
import telegram_app.paranoiabottelegram.services.HomeworkSender;
import telegram_app.paranoiabottelegram.constants.Constants;
import telegram_app.paranoiabottelegram.handlers.abstract_classes.AbstractCommandMessageHandler;
import telegram_app.paranoiabottelegram.models.Homework;
import telegram_app.paranoiabottelegram.models.UserState;
import telegram_app.paranoiabottelegram.services.HomeworkService;
import telegram_app.paranoiabottelegram.services.KeyboardService;
import telegram_app.paranoiabottelegram.services.UserStateService;
import telegram_app.paranoiabottelegram.telegram.TelegramMessageSender;

import java.util.List;

@Component
public class CheckTomorrowHomeworkHandler extends AbstractCommandMessageHandler {
    private final HomeworkService homeworkService;
    private final HomeworkSender homeworkSender;

    public CheckTomorrowHomeworkHandler(KeyboardService keyboardService,
                                        TelegramMessageSender telegramMessageSender,
                                        UserStateService userStateService, HomeworkService homeworkService, HomeworkSender homeworkSender) {
        super(keyboardService, telegramMessageSender, userStateService);
        this.homeworkService = homeworkService;
        this.homeworkSender = homeworkSender;
    }

    @Override
    protected String getTargetCommand() {
        return Constants.CHECK_TOMORROW_HOMEWORK;
    }

    @Override
    public void handle(Message message, UserState userState) {
        List<Homework> tomorrowHomeworks = homeworkService.findTomorrowHomeworks();
        if (tomorrowHomeworks.isEmpty()) {
            telegramMessageSender.sendMessage(userState.getChatId(), "Не знайдено ДЗ");
            return;
        }
        tomorrowHomeworks.forEach(
               homework -> homeworkSender.printHomework(homework, userState.getChatId())
       );
    }
}
