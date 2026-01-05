package org.example.paymentservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jms.support.converter.MappingJackson2MessageConverter;
import org.springframework.jms.support.converter.MessageConverter;
import org.springframework.jms.support.converter.MessageType;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class JmsConfig {

    @Bean
    public MessageConverter jacksonJmsMessageConverter() {
        MappingJackson2MessageConverter converter = new MappingJackson2MessageConverter();
        converter.setTargetType(MessageType.TEXT);
        converter.setTypeIdPropertyName("_type");

        // Ánh xạ để sử dụng tên đơn giản
        Map<String, Class<?>> typeIdMappings = new HashMap<>();
        typeIdMappings.put("PaymentRequest",
                org.example.paymentservice.dto.PaymentRequest.class);

        converter.setTypeIdMappings(typeIdMappings);

        return converter;
    }
}