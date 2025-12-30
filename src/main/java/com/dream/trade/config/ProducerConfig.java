package com.dream.trade.config;

import java.util.HashMap;
import java.util.Map;

import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.support.serializer.JsonSerializer;

import io.confluent.kafka.serializers.KafkaAvroSerializer;


@Configuration
public class ProducerConfig {
    

    @Value("${spring.kafka.bootstrap-servers}")
    private String bootstraps;

    @Value("${spring.kafka.schema-registry-url}")
    private String schemaRegistry;

    @Bean
    public ProducerFactory<String, Object> produce(){
        Map<String,Object> props = new HashMap<>();
        props.put(org.apache.kafka.clients.producer.ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstraps);
        props.put(org.apache.kafka.clients.producer.ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        props.put(org.apache.kafka.clients.producer.ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, KafkaAvroSerializer.class);
        props.put("schema.registry.url",schemaRegistry);

        return new DefaultKafkaProducerFactory<>(props);
        
    }

    @Bean
    public KafkaTemplate<String,Object> getKafkaTemplate(){
        return new KafkaTemplate<>(produce());
    }

}
