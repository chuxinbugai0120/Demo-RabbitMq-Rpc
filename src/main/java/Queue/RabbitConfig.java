package Queue;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.CachingConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;

@Configuration
public class RabbitConfig {

//    @Configuratio 这是 topic 版本的交换机类型
//    public class TopicRabbitConfig {
//
//        public final static String TOPIC_ONE = "topic.one";
//        public final static String TOPIC_TWO = "topic.two";
//        public final static String TOPIC_EXCHANGE = "topicExchange";
//
//        @Bean
//        public Queue queue_one(){
//            return new Queue(TOPIC_ONE);
//        }
//
//        @Bean
//        public Queue queue_two(){
//            return new Queue(TOPIC_TWO);
//        }
//
//        @Bean
//        TopicExchange exchange(){
//            return new TopicExchange(TOPIC_EXCHANGE);
//        }
//
//        @Bean
//        Binding bindingExchangeOne(Queue queue_one, TopicExchange exchange){
//            return BindingBuilder.bind(queue_one).to(exchange).with("topic.one");
//        }
//
//        @Bean
//        Binding bindingExchangeTwo(Queue queue_two, TopicExchange exchange){
//            //# 表示零个或多个词
//            //* 表示一个词
//            return BindingBuilder.bind(queue_two).to(exchange).with("topic.#");
//        }
//
//    }

    // 这是 fanout 版本的交换机类型
    @Bean
    public Queue AMessage() {
        return new Queue("fanout.A");
    }

        @Bean
        public Queue BMessage() {
            return new Queue("fanout.B");
        }

        @Bean
        public Queue CMessage() {
            return new Queue("fanout.C");
        }

        @Bean
        FanoutExchange fanoutExchange() {
            return new FanoutExchange("fanoutExchange");
        }

        @Bean
        Binding bindingExchangeA(Queue AMessage,FanoutExchange fanoutExchange) {
            return BindingBuilder.bind(AMessage).to(fanoutExchange);
        }

        @Bean
        Binding bindingExchangeB(Queue BMessage, FanoutExchange fanoutExchange) {
            return BindingBuilder.bind(BMessage).to(fanoutExchange);
        }

        @Bean
        Binding bindingExchangeC(Queue CMessage, FanoutExchange fanoutExchange) {
            return BindingBuilder.bind(CMessage).to(fanoutExchange);
        }
}
