package s22083.demo.receiver;

import jakarta.jms.Message;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.messaging.MessageHeaders;
import org.springframework.messaging.handler.annotation.Headers;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;
import s22083.demo.config.JmsConfig;
import s22083.demo.model.AlertMessage;
import s22083.demo.model.CarInfosMessage;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class CarMonitorTopicReceiver {
    private final JmsTemplate jmsTemplate;
    private final static Logger LOGGER =
            LoggerFactory.getLogger(CarMonitorTopicReceiver.class);

    @JmsListener(destination =
            JmsConfig.CAR_INFORMATION_TOPIC,
            containerFactory =
                    "topicConnectionFactory")
    public void receiveCarInformation(
            @Payload CarInfosMessage convertedMessage,
            @Headers MessageHeaders messageHeaders,
            Message message
    ) {
        LOGGER.info("Car Monitor received: " + convertedMessage);
        boolean mechanicNeeded =
                convertedMessage.getEngineTemperature() > 115 ||
                        convertedMessage.getOilPressure() < 2.5 ||
                        convertedMessage.getTirePressure() < 1.8;

        boolean driverNeeded =
                convertedMessage.getEngineTemperature() > 125 ||
                        convertedMessage.getOilPressure() < 1.5;

        if (mechanicNeeded) {
            AlertMessage mechanicAlert = AlertMessage.builder()
                    .id(convertedMessage.getId())
                    .createdAt(LocalDateTime.now())
                    .sourceMessageId(convertedMessage.getId())
                    .recipient("MECHANIC")
                    .severity(driverNeeded ? "CRITICAL" : "WARNING")
                    .message("Mechanic alert based on : " + message)
                    .engineTemperature(convertedMessage.getEngineTemperature())
                    .oilPressure(convertedMessage.getOilPressure())
                    .tirePressure(convertedMessage.getTirePressure())
                    .build();

            jmsTemplate.convertAndSend(JmsConfig.MECHANIC_ALERT_QUEUE, mechanicAlert);
        }

        if (driverNeeded) {
            AlertMessage driverAlert = AlertMessage.builder()
                    .id(convertedMessage.getId())
                    .createdAt(LocalDateTime.now())
                    .sourceMessageId(convertedMessage.getId())
                    .recipient("DRIVER")
                    .severity("CRITICAL")
                    .message("Driver alert: critical issue detected")
                    .engineTemperature(convertedMessage.getEngineTemperature())
                    .oilPressure(convertedMessage.getOilPressure())
                    .tirePressure(convertedMessage.getTirePressure())
                    .build();

            jmsTemplate.convertAndSend(JmsConfig.DRIVER_ALERT_QUEUE, driverAlert);
        }
    }

}
