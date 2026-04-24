package s22083.demo.receiver;

import jakarta.jms.Message;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.messaging.MessageHeaders;
import org.springframework.messaging.handler.annotation.Headers;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;
import s22083.demo.config.JmsConfig;
import s22083.demo.model.CarInfosMessage;

@Component
public class RaceLoggerTopicReceiver {

    private final static Logger LOGGER =
            LoggerFactory.getLogger(RaceLoggerTopicReceiver.class);

    @JmsListener(destination =
            JmsConfig.CAR_INFORMATION_TOPIC,
            containerFactory =
                    "topicConnectionFactory")
    public void receiveCarInformation(
            @Payload CarInfosMessage convertedMessage,
            @Headers MessageHeaders messageHeaders,
            Message message
            ) {
        LOGGER.info("Race logger received: " + convertedMessage);
    }
}
