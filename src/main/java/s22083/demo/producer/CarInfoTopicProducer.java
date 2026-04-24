package s22083.demo.producer;

import lombok.RequiredArgsConstructor;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import s22083.demo.config.JmsConfig;
import s22083.demo.model.CarInfosMessage;

import java.time.LocalDateTime;
import java.util.concurrent.ThreadLocalRandom;
import java.util.logging.Logger;

@Component
@RequiredArgsConstructor
public class CarInfoTopicProducer {
    private final JmsTemplate jmsTemplate;
    private final static Logger LOGGER = Logger.getLogger(CarInfoTopicProducer.class.getName());

    @Scheduled(fixedRate = 10000)
    public void produce() {
        CarInfosMessage message = CarInfosMessage.builder()
                .id(CarInfosMessage.nextId())
                .createdAt(LocalDateTime.now())
                .engineTemperature(ThreadLocalRandom.current().nextDouble(90, 130))
                .oilPressure(ThreadLocalRandom.current().nextDouble(1.0, 6.0))
                .tirePressure(ThreadLocalRandom.current().nextDouble(1.5, 2.5))
                .speed(ThreadLocalRandom.current().nextDouble(180, 340))
                .message("Car informations")
                .build();
        jmsTemplate.convertAndSend(JmsConfig.CAR_INFORMATION_TOPIC,
                message);
        System.out.println(message);
        LOGGER.info("Sent message: " + message);
    }
}
