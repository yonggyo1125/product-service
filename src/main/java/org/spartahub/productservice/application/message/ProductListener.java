package org.spartahub.productservice.application.message;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class ProductListener {

    @RabbitListener(queues = "hub")
    public void onMessage(ProductMessage message) {
        log.info("수신받은 메세지: {}", message);
    }
}
