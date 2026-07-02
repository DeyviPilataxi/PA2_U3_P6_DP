package ec.edu.uce.application.service;

import java.time.LocalDate;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import ec.edu.uce.domain.model.Factura;
import ec.edu.uce.domain.model.Mail;
import ec.edu.uce.domain.model.Reporte;
import ec.edu.uce.infraestructure.repository.FacturaRepositoryImpl;
import ec.edu.uce.interceptores.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class FacturaServiceParalelo {

    @Inject
    private FacturaRepositoryImpl facturaRepositoryImpl;

    @Inject
    private ReporteService reporteService;

    @Inject
    private MailService mailService;

    @MedirTiempo
    public void guardar(Factura factura) {

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo factra service paralelo " + nombreHilo);
        System.out.println("ID:" + Thread.currentThread().threadId());

        this.facturaRepositoryImpl.persist(factura);

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        Reporte repo = new Reporte();
        repo.setNombre("juan");
        repo.setReportType("aprobado");
        ReporteServiceTarea reporteTarea = new ReporteServiceTarea(repo, reporteService);
        Future<?> reporteFuture = executorService.submit(reporteTarea);

        Mail mail = new Mail();
        mail.setAsunto("investigacion");
        mail.setContenido("estoy enviando mi investigacion");
        mail.setDestinatario("director");
        mail.setFecha(LocalDate.of(2026, 01, 12));
        MailServiceTarea mailTarea = new MailServiceTarea(mail, mailService);
        // Future<?> mailFuture = executorService.submit(mailTarea);

        try {

            // el get asegura se termine que los 2 ejecute
            Thread.sleep(2000);
        } catch (Exception e) {

        }
        executorService.shutdown();
    }

}
