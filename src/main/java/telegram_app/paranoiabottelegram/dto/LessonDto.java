package telegram_app.paranoiabottelegram.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class LessonDto {
    @JsonProperty("d")
    private LocalDate date;

    @JsonProperty("li")
    private Integer lessonNumber;

    @JsonProperty("ls")
    private LocalTime startTime;

    @JsonProperty("le")
    private LocalTime endTime;

    @JsonProperty("vr")
    private String auditory;

    @JsonProperty("t")
    private String lecturer;

    @JsonProperty("l")
    private String discipline;

    @JsonProperty("lt")
    private LessonType lessonType;

    @JsonProperty("g")
    private String group;

    @JsonProperty("link")
    private String link;
}