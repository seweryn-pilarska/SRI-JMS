package s22083.demo.receiver;

import lombok.RequiredArgsConstructor;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;
import s22083.demo.config.JmsConfig;
import s22083.demo.model.PitstopDecisionMessage;
import s22083.demo.model.PitstopRequestMessage;

import java.time.LocalDateTime;
import java.util.concurrent.ThreadLocalRandom;
import java.util.logging.Logger;

@Component
@RequiredArgsConstructor
public class TeamLeaderDecisionReceiver {
    private static final Logger LOGGER = Logger.getLogger(TeamLeaderDecisionReceiver.class.getName());

    @JmsListener(destination =
            JmsConfig.PITSTOP_REQUEST_QUEUE,
            containerFactory = "queueConnectionFactory")
    public PitstopDecisionMessage receive(PitstopRequestMessage request) {
        boolean accepted = ThreadLocalRandom.current().nextBoolean();
        PitstopDecisionMessage decision = PitstopDecisionMessage.builder()
                .id(request.getId())
                .createdAt(LocalDateTime.now())
                .requestId(request.getId())
                .accepted(accepted)
                .message(accepted ? "Pit stop accepted" : "Pit stop rejected")
                .build();
        LOGGER.info("REQUEST-REPLY: Team leader received request: " + request);
        LOGGER.info("REQUEST-REPLY: Team leader sends reply: " + decision);
        return decision;
    }
}
