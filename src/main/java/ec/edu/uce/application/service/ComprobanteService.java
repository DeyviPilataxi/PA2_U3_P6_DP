package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Comprobante;
import ec.edu.uce.infraestructure.repository.ComprobanteRepositoryImpl;
//import ec.edu.uce.interceptores.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class ComprobanteService {

    @Inject
    ComprobanteRepositoryImpl comprobanteRepository;

    // @MedirTiempo
    @Transactional
    public void guardar(Comprobante comprobante) {

        Thread hilo = Thread.currentThread();

        System.out.println("-----------------------------------");
        System.out.println("Método interno: guardar comprobante");
        System.out.println("Nombre del hilo: " + hilo.getName());
        System.out.println("ID del hilo: " + hilo.getId());
        System.out.println("-----------------------------------");

        try {
            Thread.sleep(400);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

            throw new IllegalStateException(
                    "El registro del comprobante fue interrumpido",
                    e);
        }

        comprobanteRepository.persist(comprobante);

        System.out.println("Comprobante guardado correctamente");
        System.out.println(
                "Número de comprobante: "
                        + comprobante.getNumero());
    }
}