package s22083.demo.model;

import lombok.*;
import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;
import tools.jackson.databind.ext.javatime.deser.LocalDateDeserializer;
import tools.jackson.databind.ext.javatime.ser.LocalDateSerializer;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class AlertMessage {
    private static long idIndex = 0;

    public static long nextId() {
        return idIndex++;
    }

    @JsonDeserialize(using = LocalDateDeserializer.class)
    @JsonSerialize(using = LocalDateSerializer.class)
    private LocalDateTime createdAt;
    private long id;
    private String message;
    private Long sourceMessageId;
    private String recipient;   // MECHANIC or DRIVER
    private String severity; //warning or critical

    public Double getEngineTemperature() {
        return engineTemperature;
    }

    public Double getOilPressure() {
        return oilPressure;
    }

    public Double getTirePressure() {
        return tirePressure;
    }

    private Double engineTemperature;
    private Double oilPressure;
    private Double tirePressure;
}
