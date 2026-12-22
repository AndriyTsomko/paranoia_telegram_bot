package telegram_app.paranoiabottelegram.services;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import telegram_app.paranoiabottelegram.dto.LessonDto;
import telegram_app.paranoiabottelegram.entity.DisciplineEntity;
import telegram_app.paranoiabottelegram.entity.LecturerEntity;
import telegram_app.paranoiabottelegram.models.Discipline;
import telegram_app.paranoiabottelegram.models.DisciplineLecturer;
import telegram_app.paranoiabottelegram.models.Lecturer;
import telegram_app.paranoiabottelegram.parsers.JsLessonParser;
import telegram_app.paranoiabottelegram.repository.mapper.LessonDtoMapper;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

@Component
@RequiredArgsConstructor
public class ScheduleSyncService {
    private final JsLessonParser jsLessonParser;
    private final LessonService lessonService;
    private final LecturerService lecturerService;
    private final DisciplineService disciplineService;
    private final DisciplineLecturerService disciplineLecturerService;
    private final LessonDtoMapper lessonDtoMapper;

    @Scheduled(fixedRate = 6, timeUnit = TimeUnit.HOURS)
    public void syncSchedule() {
        List<LessonDto> lessonDtos = jsLessonParser.readLessons();
        syncDisciplineLecturers(lessonDtos);
        lessonService.replaceAll(lessonDtos.stream().map(lessonDtoMapper::toModel).toList());
    }

    private void syncDisciplineLecturers(List<LessonDto> lessonDtos) {
        lessonDtos.forEach(
                lessonDto -> {
                    Lecturer lecturer = Lecturer.builder().name(lessonDto.getLecturer()).build();
                    Discipline discipline = Discipline.builder().name(lessonDto.getDiscipline()).build();

                    Long disciplineEntityId;
                    Long lecturerEntityId;

                    Optional<Discipline> disciplineByName =
                            disciplineService.findByName(discipline.getName());

                    if (disciplineByName.isPresent()) {
                        disciplineEntityId = disciplineByName.get().getId();
                    } else {
                        DisciplineEntity disciplineEntity = disciplineService.save(discipline);
                        disciplineEntityId = disciplineEntity.getId();
                    }

                    Optional<Lecturer> lecturerByName = lecturerService.findByName(lecturer.getName());

                    if (lecturerByName.isPresent()) {
                        lecturerEntityId = lecturerByName.get().getId();
                    } else {
                        LecturerEntity lecturerEntity = lecturerService.save(lecturer);
                        lecturerEntityId = lecturerEntity.getId();
                    }

                    Optional<DisciplineLecturer> byLecturerIdAndDisciplineId = disciplineLecturerService
                            .findByLecturerIdAndDisciplineId
                                    (lecturerEntityId, disciplineEntityId);

                    DisciplineLecturer disciplineLecturer = DisciplineLecturer.builder()
                            .discipline(discipline)
                            .lecturer(lecturer)
                            .build();

                    if (byLecturerIdAndDisciplineId.isEmpty()) {
                        disciplineLecturer.getDiscipline().setId(disciplineEntityId);
                        disciplineLecturer.getLecturer().setId(lecturerEntityId);
                        disciplineLecturerService.save(disciplineLecturer);
                    }
                }

        );
    }
}
