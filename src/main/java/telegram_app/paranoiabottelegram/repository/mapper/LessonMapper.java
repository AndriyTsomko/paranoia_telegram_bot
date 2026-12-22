package telegram_app.paranoiabottelegram.repository.mapper;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import telegram_app.paranoiabottelegram.entity.LessonEntity;
import telegram_app.paranoiabottelegram.models.Lesson;

@Component
@RequiredArgsConstructor
public class LessonMapper implements MapperInterface<Lesson, LessonEntity>{
    private final DisciplineLecturerMapper disciplineLecturerMapper;

    @Override
    public LessonEntity toEntity(Lesson lesson) {
        return LessonEntity.builder()
                .id(lesson.getId())
                .date(lesson.getDate())
                .lessonNumber(lesson.getLessonNumber())
                .startTime(lesson.getStartTime())
                .endTime(lesson.getEndTime())
                .auditory(lesson.getAuditory())
                .disciplineLecturer(disciplineLecturerMapper.toEntity(lesson.getDisciplineLecturer()))
                .lessonType(lesson.getLessonType())
                .group(lesson.getGroup())
                .link(lesson.getLink())
                .build();
    }

    @Override
    public Lesson toModel(LessonEntity lessonEntity) {
        return Lesson.builder()
                .id(lessonEntity.getId())
                .date(lessonEntity.getDate())
                .lessonNumber(lessonEntity.getLessonNumber())
                .startTime(lessonEntity.getStartTime())
                .endTime(lessonEntity.getEndTime())
                .auditory(lessonEntity.getAuditory())
                .disciplineLecturer(disciplineLecturerMapper.toModel(lessonEntity.getDisciplineLecturer()))
                .lessonType(lessonEntity.getLessonType())
                .group(lessonEntity.getGroup())
                .link(lessonEntity.getLink())
                .build();
    }
}
