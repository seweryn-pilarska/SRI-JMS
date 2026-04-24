package s22083.demo.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import s22083.demo.model.PitstopDecisionMessage;
import s22083.demo.requestreply.DriverPitstopRequestor;

import java.util.logging.Logger;

@Component
@RequiredArgsConstructor
public class PitstopTestRunner implements CommandLineRunner {

    private final DriverPitstopRequestor driverPitstopRequestor;
    private static final Logger LOGGER = Logger.getLogger(PitstopTestRunner.class.getName());

    @Override
    public void run(String... args) {
        LOGGER.info("REQUEST-REPLY TEST STARTED");
        PitstopDecisionMessage decision = driverPitstopRequestor.requestPitstop();
        LOGGER.info("REQUEST-REPLY RESULT: " + decision);
    }
}