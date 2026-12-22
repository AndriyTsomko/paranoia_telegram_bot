package telegram_app.paranoiabottelegram.repository.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import telegram_app.paranoiabottelegram.entity.DisciplineLecturerEntity;

import java.util.List;

@Repository
public interface JpaDisciplineLecturerRepository extends JpaRepository<DisciplineLecturerEntity, Long> {
    List<DisciplineLecturerEntity> findDisciplineLecturerEntitiesByDisciplineId(Long disciplineId);
    List<DisciplineLecturerEntity> findFirstByLecturerNameAndDisciplineName(String lecturerName, String disciplineName);
    List<DisciplineLecturerEntity> findDisciplineLecturerEntityByLecturerIdAndDisciplineId(Long lecturerId, Long disciplineId);
}
