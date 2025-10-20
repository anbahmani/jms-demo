package com.example.jmsdemo;

import org.apache.activemq.artemis.jms.client.ActiveMQConnectionFactory;

public final class JMSConfig {
    public static final String DEFAULT_BROKER_URL = "tcp://localhost:61616";
    public static final String DEFAULT_USER = "admin";
    public static final String DEFAULT_PASSWORD = "admin";

    private JMSConfig() {}

    public static ActiveMQConnectionFactory connectionFactory() {
        String url = System.getProperty("BROKER_URL", DEFAULT_BROKER_URL);
        String user = System.getProperty("BROKER_USER", DEFAULT_USER);
        String pass = System.getProperty("BROKER_PASS", DEFAULT_PASSWORD);
        return new ActiveMQConnectionFactory(url, user, pass);
    }

    public static String queueName() {
        return System.getProperty("QUEUE_NAME", "OrdersQueue");
    }

    public static String topicName() {
        return System.getProperty("TOPIC_NAME", "Announcements");
    }
}
