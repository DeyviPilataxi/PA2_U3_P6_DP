package ec.edu.uce.application.service;

import java.time.LocalDate;
import java.util.concurrent.CompletableFuture;

import ec.edu.uce.domain.model.Factura;
import ec.edu.uce.domain.model.Mail;
import ec.edu.uce.domain.model.Reporte;
import ec.edu.uce.infraestructure.repository.FacturaRepositoryImpl;
import ec.edu.uce.interceptores.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class FacturaServiceCompletableFuture {

    @Inject
    private FacturaRepositoryImpl facturaRepository;

    @Inject
    private ReporteService reporteService;

    @Inject
    private MailService mailService;

    @MedirTiempo
    public void guardar(Factura factura) {

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo factura service" + nombreHilo);
        System.out.println("ID:" + Thread.currentThread().threadId());

        this.facturaRepository.persist(factura);

        Reporte repo = new Reporte();
        repo.setNombre("juan");
        repo.setReportType("aprobado");

        CompletableFuture<Void> completableReporte = CompletableFuture
                .runAsync(() -> this.reporteService.guardar(repo));// ejecuta de manera paralela

        Mail mail = new Mail();
        mail.setAsunto("investigacion");
        mail.setContenido("estoy enviando mi investigacion");
        mail.setDestinatario("director");
        mail.setFecha(LocalDate.of(2026, 01, 12));

        CompletableFuture<Void> completableMail = CompletableFuture.runAsync(() -> this.mailService.guardar(mail));// ejecuta
                                                                                                                   // de
                                                                                                                   // manera
                                                                                                                   // paralela

        // espera hasta que las dos tareas/hilos se termine
        CompletableFuture.allOf(completableReporte, completableMail).join();

    }

}
