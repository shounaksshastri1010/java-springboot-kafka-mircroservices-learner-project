//This class becomes spring based configuration class. Used for configuring the project. We can define spring beans.
package com.ztech.orderservice.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    @Value("${spring.kafka.topic.name}")
    private String topicName;

    //spring bean for kafka topic
    //Spring will automatically create the kafka topic in the kafka broker whenever we start the application.
    @Bean
    public NewTopic topic(){
	return TopicBuilder.name(topicName).build(); //this will create an instance of new topic
    }
}
