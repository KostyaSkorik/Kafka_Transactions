package by.kostya.skorik.transferservice.ui;


import by.kostya.skorik.transferservice.model.TransferRestModel;
import by.kostya.skorik.transferservice.service.TransferService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transfers")
public class TransferController {
        private final TransferService transferService;

        public TransferController(TransferService transferService) {
            this.transferService = transferService;
        }


    @PostMapping
    public boolean transfer(@RequestBody TransferRestModel transferRestModel){
        return transferService.transfer(transferRestModel);
    }
}
