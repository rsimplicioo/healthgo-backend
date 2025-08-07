package br.com.rsimplicio.healthgobackend;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "JWT_SECRET=TesteMuitoSecreto")
class HealthgoBackendApplicationTests {

    @Test
    void contextLoads() {
    }

}
