package org.kk.user;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "org.kk")
public class UserMsAppApplication {

    static void main(String[] args) {
        SpringApplication.run(UserMsAppApplication.class, args);
    }

}
