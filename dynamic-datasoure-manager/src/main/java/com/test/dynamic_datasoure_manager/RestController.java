package com.test.dynamic_datasoure_manager;

import com.test.dynamic_datasoure_manager.Entity.CommonUserProperties;
import com.test.dynamic_datasoure_manager.Entity.CommonUserPropertiesRepository;
import com.test.dynamic_datasoure_manager.Entity.CscUserProperties;
import com.test.dynamic_datasoure_manager.Entity.CscUserPropertiesRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.Optional;

@Slf4j
@org.springframework.web.bind.annotation.RestController
public class RestController {

    @Autowired
    private CommonUserPropertiesRepository commonUserPropertiesRepository;
    @Autowired
    private CscUserPropertiesRepository cscUserPropertiesRepository;

    @GetMapping("/welcome")
    public String message() {
        return "Hello!";
    }

    @PostMapping("/getUser")
    public ResponseEntity<?> getUser(@RequestHeader("bankCode") String bankCode, @RequestHeader("userName") String username) {
        switch (bankCode) {
            case "common": {
                Optional<CommonUserProperties> commonUserProperties = commonUserPropertiesRepository.findByUserName(username);
                if (commonUserProperties.isPresent()) {
                    System.out.println(commonUserProperties.get());
                    return new ResponseEntity<>(commonUserProperties.get(), HttpStatus.OK);
                } else {
                    return new ResponseEntity<>("User not found in common admin db .",HttpStatus.NOT_FOUND);
                }
            }
            case "csc": {
                Optional<CscUserProperties> cscUserProperties = cscUserPropertiesRepository.findByUserName(username);
                if (cscUserProperties.isPresent()) {
                    System.out.println(cscUserProperties.get());
                    return new ResponseEntity<>(cscUserProperties.get(),HttpStatus.OK);
                } else {
                    return new ResponseEntity<>("User not found in csc admin db .",HttpStatus.NOT_FOUND);
                }
            }
            default: {
                return new ResponseEntity<>("Unknown bank code.",HttpStatus.BAD_REQUEST);
            }
        }
    }
}
