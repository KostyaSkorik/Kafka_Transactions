package by.kostya.skorik.transferservice.service.impl;

import by.kostya.skorik.core.DepositRequestedEvent;
import by.kostya.skorik.core.WithdrawalRequestedEvent;
import by.kostya.skorik.transferservice.error.TransferServiceException;
import by.kostya.skorik.transferservice.model.TransferRestModel;
import by.kostya.skorik.transferservice.persistance.TransferEntity;
import by.kostya.skorik.transferservice.persistance.TransferRepository;
import by.kostya.skorik.transferservice.service.TransferService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestClient;

import java.util.UUID;

@Service
public class TransferServiceImpl implements TransferService {
    private static final Logger LOGGER = LoggerFactory.getLogger(TransferServiceImpl.class);
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final Environment environment;
    private final RestClient restClient;
    private final TransferRepository transferRepository;

    public TransferServiceImpl(KafkaTemplate<String, Object> kafkaTemplate, Environment environment, RestClient restClient, TransferRepository transferRepository) {
        this.kafkaTemplate = kafkaTemplate;
        this.environment = environment;
        this.restClient = restClient;
        this.transferRepository = transferRepository;
    }


    @Override
    //одной аннатацией и для бд и для кафки(за счет KafkaTransactionManager)
    //rollback происходит по uncheked exceptions. Но это можно настройить спомощью
    //rollbackFor = ,noRollbackFor =
    @Transactional("transactionManager")
    public boolean transfer(TransferRestModel transferRestModel) {
        WithdrawalRequestedEvent withdrawalRequestedEvent = new WithdrawalRequestedEvent(
                transferRestModel.getSenderId(),
                transferRestModel.getRecepientId(),
                transferRestModel.getAmount()
        );
        DepositRequestedEvent depositRequestedEvent = new DepositRequestedEvent(
                transferRestModel.getSenderId(),
                transferRestModel.getRecepientId(),
                transferRestModel.getAmount()
        );

        try {
            TransferEntity transferEntity = new TransferEntity();
            BeanUtils.copyProperties(transferRestModel,transferEntity);
            transferEntity.setTransferId(UUID.randomUUID().toString());
            transferRepository.save(transferEntity);


            kafkaTemplate.send(environment.getProperty("withdrawal-money-topic", "withdrawal-money-topic"),
                    withdrawalRequestedEvent);

            callRemoteService();

            kafkaTemplate.send(environment.getProperty("deposit-money-topic", "deposit-money-topic"),
                    depositRequestedEvent);
        } catch (Exception e) {
            LOGGER.error(e.getMessage(), e);
            throw new TransferServiceException(e);
        }
        return true;
    }

    private void callRemoteService() {

        ResponseEntity<String> response = restClient.
                get()
                .uri("http://localhost:8090/mock/200")
                .retrieve()
                .toEntity(String.class);
    }

}
