package com.inventario.messaging;

import org.apache.activemq.ActiveMQConnectionFactory;

import javax.jms.Connection;
import javax.jms.Session;
import javax.jms.MessageProducer;
import javax.jms.TextMessage;
import javax.jms.Queue;

public class Productor {

    public static void main(String[] args) {
        try {
            // Conexión con ActiveMQ
            ActiveMQConnectionFactory factory = new ActiveMQConnectionFactory("tcp://localhost:61616");
            Connection connection = factory.createConnection("admin", "admin");
            connection.start();

            // Crear sesión
            Session session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);

            // Crear cola
            Queue queue = session.createQueue("miCola");

            // Crear productor
            MessageProducer producer = session.createProducer(queue);

            // Crear mensaje
            TextMessage message = session.createTextMessage("Hola desde ActiveMQ 🚀");

            // Enviar mensaje
            producer.send(message);

            System.out.println("Mensaje enviado correctamente");

            // Cerrar conexión
            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
