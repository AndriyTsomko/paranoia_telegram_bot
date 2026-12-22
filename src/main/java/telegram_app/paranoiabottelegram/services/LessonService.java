package telegram_app.paranoiabottelegram.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import telegram_app.paranoiabottelegram.entity.LessonEntity;
import telegram_app.paranoiabottelegram.models.Lesson;
import telegram_app.paranoiabottelegram.repository.jpa.JpaLessonRepository;
import telegram_app.paranoiabottelegram.repository.mapper.DisciplineLecturerMapper;
import telegram_app.paranoiabottelegram.repository.mapper.LessonDtoMapper;
import telegram_app.paranoiabottelegram.repository.mapper.LessonMapper;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LessonService implements ServiceInterface<Lesson, LessonEntity, Long>{

    private final LessonMapper lessonMapper;
    private final JpaLessonRepository repository;
    private final DisciplineLecturerMapper disciplineLecturerMapper;
    private final LessonDtoMapper lessonDtoMapper;

    @Override
    public LessonEntity save(Lesson lesson) {
        return repository.save(lessonMapper.toEntity(lesson));
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public void update(Lesson modelToUpdate, Lesson newModel) {
        LessonEntity lessonEntity = repository.findById(modelToUpdate.getId())
                .orElseThrow(() -> new RuntimeException(
                        String.format(
                                "Пару з id %d не було знайдено",
                                newModel.getId()
                        )
                ));
        lessonEntity.setDate(newModel.getDate());
        lessonEntity.setLessonNumber(newModel.getLessonNumber());
        lessonEntity.setStartTime(newModel.getStartTime());
        lessonEntity.setEndTime(newModel.getEndTime());
        lessonEntity.setAuditory(newModel.getAuditory());
        lessonEntity.setDisciplineLecturer(disciplineLecturerMapper.toEntity(newModel.getDisciplineLecturer()));
        lessonEntity.setLessonType(newModel.getLessonType());
        lessonEntity.setLink(newModel.getLink());
        lessonEntity.setGroup(newModel.getGroup());
        repository.save(lessonEntity);
    }

    @Override
    public List<Lesson> findAll() {
        return repository.findAll().stream().map(lessonMapper::toModel).toList();
    }

    @Override
    public Optional<Lesson> findById(Long id) {
        return repository.findById(id).stream().map(lessonMapper::toModel).findFirst();
    }

    @Transactional
    public void replaceAll(List<Lesson> lessons) {
        repository.deleteAllInBatch();
        repository.saveAll(lessons.stream()
                .map(lessonMapper::toEntity)
                .toList());
    }
}
