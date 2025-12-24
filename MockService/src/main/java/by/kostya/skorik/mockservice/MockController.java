package by.kostya.skorik.mockservice;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mock")
public class MockController {
    
    @GetMapping("/200")
    public ResponseEntity<String> returnOk(){
        return ResponseEntity.ok().body("200");
    }
}
