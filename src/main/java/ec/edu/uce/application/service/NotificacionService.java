package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Notificacion;
import ec.edu.uce.infraestructure.repository.NotificacionRepositoryImpl;
import ec.edu.uce.interceptores.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class NotificacionService {

    @Inject
    NotificacionRepositoryImpl notificacionRepository;

    @MedirTiempo
    @Transactional
    public void guardar(Notificacion notificacion) {

        Thread hilo = Thread.currentThread();

        System.out.println("-----------------------------------");
        System.out.println("Método interno: guardar notificación");
        System.out.println("Nombre del hilo: " + hilo.getName());
        System.out.println("ID del hilo: " + hilo.getId());
        System.out.println("-----------------------------------");

        try {
            Thread.sleep(250);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

            throw new IllegalStateException(
                    "El envío de la notificación fue interrumpido",
                    e);
        }

        notificacionRepository.persist(notificacion);

        System.out.println("Notificación guardada correctamente");
        System.out.println(
                "Destinatario: "
                        + notificacion.getDestinatario());
        System.out.println(
                "Estado: "
                        + notificacion.getEstado());
    }
}