package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Pago;
import ec.edu.uce.infraestructure.repository.PagoRepositoryImpl;
import ec.edu.uce.interceptores.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class PagoService {

    @Inject
    PagoRepositoryImpl pagoRepository;

    @MedirTiempo
    @Transactional
    public void guardar(Pago pago) {

        Thread hilo = Thread.currentThread();

        System.out.println("-----------------------------------");
        System.out.println("Método interno: guardar pago");
        System.out.println("Nombre del hilo: " + hilo.getName());
        System.out.println("ID del hilo: " + hilo.getId());
        System.out.println("-----------------------------------");

        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

            throw new IllegalStateException(
                    "El registro del pago fue interrumpido",
                    e);
        }

        pagoRepository.persist(pago);

        System.out.println("Pago guardado correctamente");
        System.out.println("Total pagado: $" + pago.getTotal());
        System.out.println("Método de pago: " + pago.getMetodo());
    }
}