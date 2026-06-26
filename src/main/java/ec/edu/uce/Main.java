package ec.edu.uce;

import java.time.LocalDate;

import ec.edu.uce.application.service.FacturaService;
import ec.edu.uce.application.service.MailService;
import ec.edu.uce.application.service.ReporteService;
import ec.edu.uce.domain.model.Factura;
import ec.edu.uce.domain.model.Mail;
import ec.edu.uce.domain.model.Reporte;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        // private FacturaService facturaService;
        private MailService mailService;

        @Inject
        private ReporteService reporteService;

        @Override
        public int run(String... args) {

            System.out.println("Test");

            /*
             * Factura f = new Factura();
             * f.setFecha(LocalDate.of(2026, 10, 1));
             * f.setNumero("0013472");
             * f.setRuc("12637283930");
             * 
             * // this.facturaService.guardar(f);
             * 
             * Factura fact = this.facturaService.buscarPorId(1);
             * System.out.println(fact.getNumero());
             * 
             * System.out.println(f.getNumero());
             * 
             */

            Mail m = new Mail();
            m.setDestinatario("Joel");
            m.setAsunto("rectificacion");
            m.setContenido("pido rectificacion");
            m.setFecha(LocalDate.of(2026, 03, 20));

            this.mailService.guardar(m);

            Mail mail = this.mailService.buscarPorId(1);
            System.out.println(m.getDestinatario());

            Reporte r = new Reporte();
            r.setNombre("nombre de reporte");
            r.setReportType("Pdf");
            r.setStatus("COMPLETED");
            r.setFecha(LocalDate.of(2025, 02, 24));

            this.reporteService.guardar(r);

            Reporte reporte = this.reporteService.buscarPorId(1);
            System.out.println(r.getNombre());

            return 0;
        }

    }

}
