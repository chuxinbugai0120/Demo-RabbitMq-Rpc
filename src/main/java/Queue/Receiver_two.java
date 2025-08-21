package Queue;

import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RabbitListener(queues = {"topic.two" , "fanout.B"} )
public class Receiver_two{

    @RabbitHandler
    public void process(String message) {
        System.out.println("当前的队列 topic.two");
        System.out.println("Receiver  : " + message);
    }

}
