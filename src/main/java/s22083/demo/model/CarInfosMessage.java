package s22083.demo.model;

import lombok.*;
import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import tools.jackson.databind.ext.javatime.deser.LocalDateDeserializer;
import tools.jackson.databind.ext.javatime.ser.LocalDateSerializer;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class CarInfosMessage {
    private static long idIndex = 0;

    public static long nextId() {
        return idIndex++;
    }

    @JsonDeserialize(using = LocalDateDeserializer.class)
    @JsonSerialize(using = LocalDateSerializer.class)
    private LocalDateTime createdAt;
    private long id;
    private String message;

    public Double getEngineTemperature() {
        return engineTemperature;
    }

    public Double getOilPressure() {
        return oilPressure;
    }

    public Double getTirePressure() {
        return tirePressure;
    }

    public Double getSpeed() {
        return speed;
    }

    private Double engineTemperature;
    private Double oilPressure;
    private Double tirePressure;
    private Double speed;

}
