package com.inventario.app;

import com.inventario.messaging.Productor;
import com.inventario.messaging.Consumidor;

public class Main {

    public static void main(String[] args) {

        System.out.println("Iniciando aplicación...");

        try {
            // Enviar mensaje
            Productor productor = new Productor();
            

            // Recibir mensaje
            Consumidor consumidor = new Consumidor();
            

        } catch (Exception e) {
            System.out.println("Error en ejecución:");
            e.printStackTrace();
        }
    }
}