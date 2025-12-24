package by.kostya.skorik.withdrawalservice.handler;


import by.kostya.skorik.core.WithdrawalRequestedEvent;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@KafkaListener(topics = "withdrawal-money-topic")
public class WithdrawalHandler {

    @KafkaHandler
    public void gerTransfer(WithdrawalRequestedEvent withdrawalRequestedEvent) {
        System.out.println("Send " + withdrawalRequestedEvent.getAmount() + " from " + withdrawalRequestedEvent.getSenderId() + " to " + withdrawalRequestedEvent.getRecepientId());
    }
}
