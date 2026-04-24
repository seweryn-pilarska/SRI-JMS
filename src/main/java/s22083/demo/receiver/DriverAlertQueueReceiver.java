package s22083.demo.receiver;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;
import s22083.demo.config.JmsConfig;
import s22083.demo.model.AlertMessage;

import java.util.logging.Logger;

@Component
public class DriverAlertQueueReceiver {
    private static final Logger LOGGER = Logger.getLogger(DriverAlertQueueReceiver.class.getName());

    @JmsListener(destination =
            JmsConfig.DRIVER_ALERT_QUEUE,
            containerFactory = "queueConnectionFactory")
    public void receive(AlertMessage message) {
        LOGGER.info("Driver received: " + message);
    }
}
