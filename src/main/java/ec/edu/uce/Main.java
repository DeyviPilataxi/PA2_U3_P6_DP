package ec.edu.uce;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.application.service.FacturaService;
import ec.edu.uce.application.service.FacturaServiceCompletableFuture;
import ec.edu.uce.application.service.FacturaServiceParalelo;
import ec.edu.uce.application.service.MailService;
import ec.edu.uce.application.service.PedidoService;
import ec.edu.uce.application.service.ProductoService;
import ec.edu.uce.application.service.ReporteService;
import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Factura;
import ec.edu.uce.domain.model.Mail;
import ec.edu.uce.domain.model.Pedido;
import ec.edu.uce.domain.model.Producto;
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

        // @Inject
        // private FacturaServiceCompletableFuture facturaServiceCompletableFuture;
        // private FacturaServiceParalelo facturaServiceParalelo;

        // private FacturaService facturaService;
        // private MailService mailService;

        @Inject
        private ProductoService productoService;
        // private ReporteService reporteService;

        // @Inject
        // private PedidoService pedidoService;

        // @Inject

        // private EstudianteService estudianteService;

        @Override
        public int run(String... args) throws Exception {

            String nombreHilo = Thread.currentThread().getName();
            System.out.println("nombre del hilo MAIN " + nombreHilo);
            System.out.println("ID:" + Thread.currentThread().threadId());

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

            /*
             * Mail m = new Mail();
             * m.setDestinatario("Joel");
             * m.setAsunto("rectificacion");
             * m.setContenido("pido rectificacion");
             * m.setFecha(LocalDate.of(2026, 03, 20));
             * 
             * this.mailService.guardar(m);
             * 
             * Mail mail = this.mailService.buscarPorId(1);
             * System.out.println(m.getDestinatario());
             * 
             * Reporte r = new Reporte();
             * r.setNombre("nombre de reporte");
             * r.setReportType("Pdf");
             * r.setStatus("COMPLETED");
             * r.setFecha(LocalDate.of(2025, 02, 24));
             * 
             * this.reporteService.guardar(r);
             * 
             * Reporte reporte = this.reporteService.buscarPorId(1);
             * System.out.println(r.getNombre());
             * 
             */

            /*
             * Factura f1 = new Factura();
             * f1.setFecha(LocalDate.of(2025, 11, 12));
             * f1.setNumero("12345");
             * f1.setRuc("893813991");
             * 
             * this.facturaServiceCompletableFuture.guardar(f1);
             * 
             */
            /*
             * Pedido pedido = new Pedido();
             * 
             * pedido.setCliente("Johanna Sinche");
             * pedido.setProducto("Computadora portátil");
             * pedido.setCantidad(2);
             * pedido.setPrecioUnitario(
             * new BigDecimal("750.50"));
             * pedido.setFecha(
             * LocalDate.of(2026, 7, 1));
             * 
             * this.pedidoService.guardar(pedido);
             * 
             * System.out.println("FIN DEL PROCESO DEL PEDIDO");
             */

            /*
             * Estudiante estudiante = new Estudiante();
             * 
             * estudiante.setCedula("1723456789");
             * estudiante.setNombre("Deyvi");
             * estudiante.setApellido("Pilataxi");
             * estudiante.setEdad(24);
             * 
             * this.estudianteService.crear(estudiante);
             * 
             */

            /*
             * Estudiante estudiante = new Estudiante();
             * 
             * this.estudianteService.crear(estudiante);
             * 
             * estudiante.setId(3);
             * estudiante.setEdad(26);
             * 
             * this.estudianteService.actualizar(estudiante);
             */
            /*
             * System.out.println("FIN DEL PROCESO");
             * 
             * System.out.println("actualizar estudiante");
             * estudiante.setId(3);
             * estudiante.setEdad(26);
             * 
             * this.estudianteService.actualizar(estudiante);
             * 
             * System.out.println("ELIMINANDO ESTUDIANTE...");
             * 
             * this.estudianteService.eliminar(2);
             * 
             * System.out.println("ESTUDIANTE ELIMINADO");
             * 
             */

            /*
             * List<Reporte> lista = new ArrayList<>();
             * 
             * for (int i = 0; i < 1000; i++) {
             * Reporte r1 = new Reporte();
             * r1.setNombre("juan" + i);
             * r1.setStatus("Texto prueba" + i);
             * lista.add(r1);
             * 
             * }
             * 
             * this.reporteService.guardarListaReporte(lista);
             * 
             */
            // this.reporteService.guardarListaReporteParalelo(lista);

            List<Producto> producto = new ArrayList<>();
            for (int i = 0; i < 500000; i++) {

                Producto p1 = new Producto();
                p1.setNombre("Coca cola" + i);
                p1.setPrecio(1.75);
                p1.setStock(10);
                p1.setFechaIngreso(LocalDate.of(2012, 06, 01));
                producto.add(p1);

            }
            // this.productoService.guardarListaProducto(producto);
            this.productoService.guardarListaProductoParalelo(producto);

            return 0;
        }

    }

}
