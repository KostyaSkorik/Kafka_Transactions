package by.kostya.skorik.transferservice.service;

import by.kostya.skorik.transferservice.model.TransferRestModel;

public interface TransferService {

    boolean transfer(TransferRestModel transferRestModel);
}
