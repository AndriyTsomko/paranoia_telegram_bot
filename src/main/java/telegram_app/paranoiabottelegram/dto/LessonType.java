package telegram_app.paranoiabottelegram.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonEnumDefaultValue;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum LessonType {
    PRACTICAL_SEMINAR("ПрС"),
    LECTURE("Л"),
    SEMINAR("Сем"),
    LABORATORY("Лаб"),
    @JsonEnumDefaultValue
    UNKNOWN("Невідомо");

    private final String ua;

    @JsonCreator
    public static LessonType fromValue(String value) {
        if (value == null) return UNKNOWN;
        return switch (value.trim()) {
            case "Л" -> LECTURE;
            case "Сем" -> SEMINAR;
            case "Лаб" -> LABORATORY;
            case "ПрС" -> PRACTICAL_SEMINAR;
            default -> UNKNOWN;
        };
    }
}
