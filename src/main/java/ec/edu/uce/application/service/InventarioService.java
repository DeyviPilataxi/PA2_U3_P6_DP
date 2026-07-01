package ec.edu.uce.application.service;

import ec.edu.uce.interceptores.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class InventarioService {

    @MedirTiempo
    public void verificarInventario(
            String producto,
            Integer cantidad) {

        Thread hilo = Thread.currentThread();

        System.out.println("-----------------------------------");
        System.out.println("Método interno: verificarInventario");
        System.out.println("Nombre del hilo: " + hilo.getName());
        System.out.println("ID del hilo: " + hilo.getId());
        System.out.println("-----------------------------------");

        if (producto == null || producto.isBlank()) {
            throw new IllegalArgumentException(
                    "El nombre del producto es obligatorio");
        }

        if (cantidad == null || cantidad <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad debe ser mayor que cero");
        }

        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

            throw new IllegalStateException(
                    "La verificación del inventario fue interrumpida",
                    e);
        }

        System.out.println(
                "Inventario disponible para "
                        + cantidad
                        + " unidad(es) de "
                        + producto);
    }
}