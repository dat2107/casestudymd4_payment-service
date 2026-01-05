package org.example.paymentservice.service;

import lombok.RequiredArgsConstructor;
import org.example.paymentservice.dto.PaymentRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {
    @Autowired
    private JmsTemplate jmsTemplate;

    public void processPayment(PaymentRequest payment) {
        jmsTemplate.convertAndSend("payment-queue", payment);
        System.out.println("📤 Sent to queue: " + payment);
    }
}
