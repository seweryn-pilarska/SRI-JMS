package s22083.demo.requestreply;

import lombok.RequiredArgsConstructor;
import org.springframework.jms.core.JmsMessagingTemplate;
import org.springframework.stereotype.Component;
import s22083.demo.config.JmsConfig;
import s22083.demo.config.PitstopTestRunner;
import s22083.demo.model.PitstopDecisionMessage;
import s22083.demo.model.PitstopRequestMessage;

import java.time.LocalDateTime;
import java.util.logging.Logger;

@Component
@RequiredArgsConstructor
public class DriverPitstopRequestor {
    private static final Logger LOGGER = Logger.getLogger(PitstopTestRunner.class.getName());
    private final JmsMessagingTemplate jmsMessagingTemplate;

    public PitstopDecisionMessage requestPitstop() {
        PitstopRequestMessage request = PitstopRequestMessage.builder()
                .id(PitstopRequestMessage.nextId())
                .createdAt(LocalDateTime.now())
                .driverName("Driver A")
                .reason("Tire wear too high")
                .lapNumber(15)
                .build();

        LOGGER.info("REQUEST-REPLY: Driver sends pit stop request: " + request);

        PitstopDecisionMessage decision = jmsMessagingTemplate.convertSendAndReceive(
                JmsConfig.PITSTOP_REQUEST_QUEUE,
                request,
                PitstopDecisionMessage.class
        );

        LOGGER.info("REQUEST-REPLY: Driver received decision: " + decision);

        return decision;
    }
}
