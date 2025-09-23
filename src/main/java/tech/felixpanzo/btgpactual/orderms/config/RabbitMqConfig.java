package tech.felixpanzo.btgpactual.orderms.config;

import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfig {
    public static final String ORDER_CREATED_QUEVE = "btg-pactual-order-created";
}
