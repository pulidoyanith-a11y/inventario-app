package com.inventario.messaging;

import org.apache.activemq.ActiveMQConnectionFactory;

import javax.jms.*;

public class Consumidor {
    public static void main(String[] args) {
        try {
            ActiveMQConnectionFactory factory =
                    new ActiveMQConnectionFactory("tcp://localhost:61616");

            Connection connection = factory.createConnection("admin", "admin");
            connection.start();

            Session session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);

            Destination destination = session.createQueue("miCola");

            MessageConsumer consumer = session.createConsumer(destination);

            System.out.println("Esperando mensajes...");

            Message message = consumer.receive();

            if (message instanceof TextMessage) {
                TextMessage textMessage = (TextMessage) message;
                System.out.println("Mensaje recibido: " + textMessage.getText());
            }

            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
