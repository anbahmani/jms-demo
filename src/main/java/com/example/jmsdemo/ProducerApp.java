package com.example.jmsdemo;

import jakarta.jms.JMSContext;
import jakarta.jms.Queue;
import jakarta.jms.ConnectionFactory;
import java.time.Instant;
import java.util.stream.IntStream;

public class ProducerApp {
    public static void main(String[] args) {
        ConnectionFactory cf = JMSConfig.connectionFactory();
        String qName = JMSConfig.queueName();

        try (JMSContext ctx = cf.createContext()) {
            Queue queue = ctx.createQueue(qName);
            int count = args.length > 0 ? Integer.parseInt(args[0]) : 5;
            System.out.printf("Envoi de %d messages sur '%s'%n", count, qName);

            IntStream.range(0, count).forEach(i -> {
                String payload = """
                    {
                      "type": "ORDER",
                      "orderId": %d,
                      "createdAt": "%s"
                    }
                    """.formatted(i + 1, Instant.now().toString());
                ctx.createProducer().send(queue, payload);
                System.out.println("Envoyé: " + payload.replaceAll("\\s+", " "));
            });
        }
    }
}
