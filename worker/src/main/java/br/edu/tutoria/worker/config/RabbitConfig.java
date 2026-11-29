package br.edu.tutoria.worker.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.support.converter.DefaultJacksonJavaTypeMapper;
import org.springframework.amqp.support.converter.JacksonJavaTypeMapper;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String PERGUNTAS_QUEUE = "perguntas.queue";
    public static final String RESPOSTAS_QUEUE = "respostas.queue";
    public static final String RESPOSTAS_EXCHANGE = "respostas.exchange";
    public static final String RESPOSTAS_ROUTING_KEY = "respostas";

    @Bean
    public Queue perguntasQueue() {
        return QueueBuilder.durable(PERGUNTAS_QUEUE).build();
    }

    @Bean
    public Queue respostasQueue() {
        return QueueBuilder.durable(RESPOSTAS_QUEUE).build();
    }

    @Bean
    public DirectExchange respostasExchange() {
        return new DirectExchange(RESPOSTAS_EXCHANGE, true, false);
    }

    @Bean
    public Binding respostasBinding() {
        return BindingBuilder.bind(respostasQueue())
                .to(respostasExchange())
                .with(RESPOSTAS_ROUTING_KEY);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        JacksonJsonMessageConverter converter = new JacksonJsonMessageConverter();
        DefaultJacksonJavaTypeMapper typeMapper = new DefaultJacksonJavaTypeMapper();
        typeMapper.setTypePrecedence(JacksonJavaTypeMapper.TypePrecedence.INFERRED);
        converter.setJavaTypeMapper(typeMapper);
        return converter;
    }
}