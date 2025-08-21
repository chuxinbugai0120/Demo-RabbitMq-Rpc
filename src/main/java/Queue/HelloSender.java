package Queue;

import Dao.User;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessageBuilder;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Date;

import static io.netty.handler.codec.http.HttpHeaders.setHeader;

@Component
public class HelloSender {

    @Autowired
    private AmqpTemplate rabbitTemplate;

//    //两个消息接受者都可以收到
//    public void send_one() {
//        String context = "Hi, I am message one";
//        System.out.println("Sender : " + context);
//        this.rabbitTemplate.convertAndSend(RabbitConfig.TopicRabbitConfig.TOPIC_EXCHANGE,"topic.one",context);
//    }
//
//
//    //只有TopicReceiverTwo都可以收到
//    public void send_two() {
//        String context = "Hi, I am message two";
//        System.out.println("Sender : " + context);
//        this.rabbitTemplate.convertAndSend(RabbitConfig.TopicRabbitConfig.TOPIC_EXCHANGE,"topic.two",context);
//    }

    // A、B、C三个队列绑定到Fanout交换机上面，发送端的routing_key写任何字符都会被忽略
    public void send_fanout() {
        String context = "hi, fanout msg ";
        System.out.println("Sender : " + context);
        this.rabbitTemplate.convertAndSend("fanoutExchange","", context);
    }

}