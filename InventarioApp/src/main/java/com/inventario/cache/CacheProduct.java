package com.inventario.cache;

import java.util.HashMap;
import java.util.Map;

public class CacheProduct {

    private static Map<Integer, String> cache = new HashMap<>();

    // Guardar producto en cache
    public static void addProduct(int id, String nombre) {
        cache.put(id, nombre);
        System.out.println("Producto guardado en cache: " + nombre);
    }

    // Obtener producto
    public static String getProduct(int id) {
        return cache.get(id);
    }

    // Mostrar cache
    public static void showCache() {
        System.out.println("Contenido del cache:");
        for (Map.Entry<Integer, String> entry : cache.entrySet()) {
            System.out.println("ID: " + entry.getKey() + " Nombre: " + entry.getValue());
        }
    }
}
