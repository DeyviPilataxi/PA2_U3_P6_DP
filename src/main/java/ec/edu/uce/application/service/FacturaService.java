package ec.edu.uce.application.service;

import java.time.LocalDate;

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
public class FacturaService {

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

        this.reporteService.guardar(repo);

        Mail mail = new Mail();
        mail.setAsunto("investigacion");
        mail.setContenido("estoy enviando mi investigacion");
        mail.setDestinatario("director");
        mail.setFecha(LocalDate.of(2026, 01, 12));

        this.mailService.guardar(mail);

    }

    public Factura buscarPorId(Integer id) {

        return Factura.findById(id);

    }

}
