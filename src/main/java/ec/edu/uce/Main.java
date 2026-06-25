package ec.edu.uce;

import java.time.LocalDate;

import ec.edu.uce.application.service.FacturaService;
import ec.edu.uce.domain.model.Factura;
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
        private FacturaService facturaService;

        @Override
        public int run(String... args) {

            System.out.println("Test");

            Factura f = new Factura();
            f.setFecha(LocalDate.of(2026, 10, 1));
            f.setNumero("0013472");
            f.setRuc("12637283930");

            // this.facturaService.guardar(f);

            Factura fact = this.facturaService.buscarPorId(1);
            System.out.println(fact.getNumero());

            System.out.println(f.getNumero());

            return 0;
        }

    }

}
