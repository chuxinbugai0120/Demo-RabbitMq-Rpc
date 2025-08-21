package org.example.server;

import Queue.HelloSender;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ServerApplicationTests {
    @Autowired
    private HelloSender helloSender;

    @Test
    void contextLoads() {
        helloSender.send_fanout();
    }

}
