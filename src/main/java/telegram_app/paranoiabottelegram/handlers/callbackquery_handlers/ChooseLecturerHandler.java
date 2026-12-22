package telegram_app.paranoiabottelegram.handlers.callbackquery_handlers;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.CallbackQuery;
import telegram_app.paranoiabottelegram.handlers.abstract_classes.AbstractCallbackQueryHandler;
import telegram_app.paranoiabottelegram.models.BotState;
import telegram_app.paranoiabottelegram.models.DisciplineLecturer;
import telegram_app.paranoiabottelegram.models.UserState;
import telegram_app.paranoiabottelegram.services.DisciplineLecturerService;
import telegram_app.paranoiabottelegram.services.KeyboardService;
import telegram_app.paranoiabottelegram.services.UserStateService;
import telegram_app.paranoiabottelegram.telegram.TelegramMessageSender;

import java.util.Optional;

@Component
public class ChooseLecturerHandler extends AbstractCallbackQueryHandler {
    private final DisciplineLecturerService disciplineLecturerService;

    public ChooseLecturerHandler(KeyboardService keyboardService,
                                 TelegramMessageSender telegramMessageSender,
                                 UserStateService userStateService, DisciplineLecturerService disciplineLecturerService) {
        super(keyboardService, telegramMessageSender, userStateService);
        this.disciplineLecturerService = disciplineLecturerService;
    }

    @Override
    public void handle(CallbackQuery callbackQuery, UserState userState) {
        Long chatId = userState.getChatId();
        Integer messageId = callbackQuery.getMessage().getMessageId();

        String callbackQueryData = callbackQuery.getData();

        Optional<DisciplineLecturer> disciplineLecturerOptional =
                disciplineLecturerService.findById(Long.parseLong(callbackQueryData));

        if (disciplineLecturerOptional.isPresent()) {
            DisciplineLecturer disciplineLecturer = disciplineLecturerOptional.get();
            userState.setDisciplineLecturer(disciplineLecturer);
        } else {
            userState.setState(BotState.CREATING_HOMEWORK);
            telegramMessageSender.deleteMessage(chatId,messageId);
            userStateService.save(userState);

            telegramMessageSender.sendMessage(chatId, "Помилка. Виберіть іншу дисципліну");

            telegramMessageSender.sendMessage(chatId, "Оберіть пункт меню", keyboardService.getHomeworkInlineKeyboard(userState));
            throw new RuntimeException("Помилка вибору дисципліни. Id: " + callbackQuery.getData());
        }

        userState.setState(BotState.CREATING_HOMEWORK);
        userStateService.save(userState);

        telegramMessageSender.deleteMessage(chatId,messageId);
        telegramMessageSender.sendMessage(chatId, "Оберіть пункт меню", keyboardService.getHomeworkInlineKeyboard(userState));
    }

    @Override
    protected String getAddCallback() {
        return "";
    }

    @Override
    protected String getEditCallback() {
        return "";
    }

    @Override
    protected String getPromptMessage() {
        return "";
    }

    @Override
    protected BotState getUpdateStateTo() {
        return BotState.CREATING_HOMEWORK;
    }

    @Override
    public boolean canHandle(CallbackQuery callbackQuery, UserState userState) {
        return userState.getState().equals(BotState.AWAITING_LECTURER) && find(callbackQuery.getData());
    }

    private boolean find(String data){
        return disciplineLecturerService.findAll().stream().anyMatch(model -> String.valueOf(model.getId()).equals(data));
    }
}
