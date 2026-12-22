package telegram_app.paranoiabottelegram.repository.mapper;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import telegram_app.paranoiabottelegram.dto.LessonDto;
import telegram_app.paranoiabottelegram.models.Lesson;
import telegram_app.paranoiabottelegram.services.DisciplineLecturerService;

@Component
@RequiredArgsConstructor
public class LessonDtoMapper {
    private final DisciplineLecturerService disciplineLecturerService;

    public Lesson toModel(LessonDto dto) {
        return Lesson.builder()
                .date(dto.getDate())
                .lessonNumber(dto.getLessonNumber())
                .startTime(dto.getStartTime())
                .endTime(dto.getEndTime())
                .auditory(dto.getAuditory())
                .disciplineLecturer(disciplineLecturerService.findByLecturerNameAndDisciplineName(
                        dto.getLecturer(), dto.getDiscipline()
                ).get())
                .lessonType(dto.getLessonType())
                .group(dto.getGroup())
                .link(dto.getLink())
                .build();
    }
}
