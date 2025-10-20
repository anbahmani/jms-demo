package com.example.jmsdemo;

import jakarta.jms.*;

public class ConsumerApp {
    public static void main(String[] args) {
        ConnectionFactory cf = JMSConfig.connectionFactory();
        String qName = JMSConfig.queueName();

        try (JMSContext ctx = cf.createContext(JMSContext.AUTO_ACKNOWLEDGE)) {
            Queue queue = ctx.createQueue(qName);
            JMSConsumer consumer = ctx.createConsumer(queue);
            System.out.printf("Attente de messages sur '%s'...%n", qName);

            while (true) {
                String body = consumer.receiveBody(String.class, 60000);
                if (body == null) {
                    System.out.println("Timeout atteint, fin du consommateur.");
                    break;
                }
                System.out.println("Reçu: " + body.replaceAll("\\s+", " "));
            }
        }
    }
}
