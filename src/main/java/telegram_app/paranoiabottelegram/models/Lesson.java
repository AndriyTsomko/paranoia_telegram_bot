package telegram_app.paranoiabottelegram.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import telegram_app.paranoiabottelegram.dto.LessonType;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@AllArgsConstructor
@Builder
public class Lesson {
    private Long id;
    private LocalDate date;
    private Integer lessonNumber;
    private LocalTime startTime;
    private LocalTime endTime;
    private String auditory;
    private DisciplineLecturer disciplineLecturer;
    private LessonType lessonType;
    private String group;
    private String link;
}
