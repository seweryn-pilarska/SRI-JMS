package s22083.demo.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.jms.ConnectionFactory;
import jakarta.jms.Destination;
import jakarta.jms.JMSException;
import jakarta.jms.Session;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.jms.autoconfigure.DefaultJmsListenerContainerFactoryConfigurer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jms.annotation.EnableJms;
import org.springframework.jms.config.AbstractJmsListenerContainerFactory;
import org.springframework.jms.config.DefaultJmsListenerContainerFactory;
import org.springframework.jms.support.converter.MappingJackson2MessageConverter;
import org.springframework.jms.support.converter.MessageConverter;
import org.springframework.jms.support.converter.MessageType;
import org.springframework.jms.support.destination.DynamicDestinationResolver;

@Configuration
@EnableJms
public class JmsConfig {

    public static final String CAR_INFORMATION_TOPIC = "CAR.INFORMATION.TOPIC";
    public static final String MECHANIC_ALERT_QUEUE = "MECHANIC.ALERT.QUEUE";
    public static final String DRIVER_ALERT_QUEUE = "DRIVER.ALERT.QUEUE";
    public static final String PITSTOP_REQUEST_QUEUE = "PITSTOP.REQUEST.QUEUE";

    @Bean
    public AbstractJmsListenerContainerFactory<
            ?> queueConnectionFactory(
                    @Qualifier (
                            "jmsConnectionFactory")ConnectionFactory connectionFactory,
                    DefaultJmsListenerContainerFactoryConfigurer configurer) {
        DefaultJmsListenerContainerFactory factory = new DefaultJmsListenerContainerFactory();
        configurer.configure(factory, connectionFactory);
        factory.setPubSubDomain(false);
        return factory;
    }

    @Bean
    public AbstractJmsListenerContainerFactory<
            ?> topicConnectionFactory(
            @Qualifier (
                    "jmsConnectionFactory")ConnectionFactory connectionFactory,
            DefaultJmsListenerContainerFactoryConfigurer configurer) {
        DefaultJmsListenerContainerFactory factory = new DefaultJmsListenerContainerFactory();
        configurer.configure(factory, connectionFactory);
        factory.setPubSubDomain(true);
        return factory;
    }

    @Bean
    public DynamicDestinationResolver destinationResolver() {
        return new DynamicDestinationResolver() {

            @Override
            public Destination resolveDestinationName(
                    Session session,
                    String destinationName,
                    boolean pubSubDomain
            ) throws JMSException {
                if (destinationName.endsWith(
                        ".TOPIC")) {
                    pubSubDomain = true;
                }
                return super.resolveDestinationName(session, destinationName, pubSubDomain);
            }
        };
    }

    @Bean
    public MessageConverter messageConverter() {
        MappingJackson2MessageConverter converter = new MappingJackson2MessageConverter();
        converter.setTargetType(MessageType.TEXT);
        converter.setTypeIdPropertyName("_type");

        ObjectMapper objectMapper = JsonMapper.builder()
                .addModule(new JavaTimeModule())
                .build();

        converter.setObjectMapper(objectMapper);
        return converter;
    }

}
