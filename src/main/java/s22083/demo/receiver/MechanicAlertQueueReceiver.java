package s22083.demo.receiver;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;
import s22083.demo.config.JmsConfig;
import s22083.demo.model.AlertMessage;

import java.util.logging.Logger;

@Component
public class MechanicAlertQueueReceiver {
    private static final Logger LOGGER = Logger.getLogger(MechanicAlertQueueReceiver.class.getName());

    @JmsListener(destination =
            JmsConfig.MECHANIC_ALERT_QUEUE,
            containerFactory = "queueConnectionFactory")
    public void receive(AlertMessage message) {
        String mechanicText = "Mechanic alert: engineTemperature=" + message.getEngineTemperature()
                + ", oilPressure=" + message.getOilPressure()
                + ", tirePressure=" + message.getTirePressure();
        LOGGER.info("Mechanic received: " + mechanicText);
    }
}
