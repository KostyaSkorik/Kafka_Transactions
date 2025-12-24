package by.kostya.skorik.depositservice.handler;


import by.kostya.skorik.core.DepositRequestedEvent;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@KafkaListener(topics = "deposit-money-topic")
@Component
public class DepositHandler {

    @KafkaHandler
    public void getDeposit(DepositRequestedEvent depositRequestedEvent) {
        System.out.println("Get " + depositRequestedEvent.getAmount() + " from " + depositRequestedEvent.getSenderId() + " to " + depositRequestedEvent.getRecepientId());
    }
}
