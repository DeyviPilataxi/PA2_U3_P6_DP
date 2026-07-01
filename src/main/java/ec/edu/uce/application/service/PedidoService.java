package ec.edu.uce.application.service;

import java.math.BigDecimal;
import java.time.LocalDate;

import ec.edu.uce.domain.model.Comprobante;
import ec.edu.uce.domain.model.Notificacion;
import ec.edu.uce.domain.model.Pago;
import ec.edu.uce.domain.model.Pedido;
import ec.edu.uce.infraestructure.repository.PedidoRepositoryImpl;
import ec.edu.uce.interceptores.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class PedidoService {

        @Inject
        PedidoRepositoryImpl pedidoRepository;

        @Inject
        InventarioService inventarioService;

        @Inject
        PagoService pagoService;

        @Inject
        ComprobanteService comprobanteService;

        @Inject
        NotificacionService notificacionService;

        @MedirTiempo
        @Transactional
        public void guardar(Pedido pedido) {

                Thread hilo = Thread.currentThread();

                System.out.println("-----------------------------------");
                System.out.println("Método principal: guardar pedido");
                System.out.println("Nombre del hilo: " + hilo.getName());
                System.out.println("ID del hilo: " + hilo.getId());
                System.out.println("-----------------------------------");

                inventarioService.verificarInventario(
                                pedido.getProducto(),
                                pedido.getCantidad());

                pedido.setEstado("REGISTRADO");
                pedidoRepository.persist(pedido);

                BigDecimal total = pedido.getPrecioUnitario()
                                .multiply(BigDecimal.valueOf(pedido.getCantidad()));

                Pago pago = new Pago();
                pago.setPedidoId(pedido.getId());
                pago.setTotal(total);
                pago.setMetodo("Tarjeta");
                pago.setFecha(LocalDate.now());
                pago.setEstado("APROBADO");

                pagoService.guardar(pago);

                Comprobante comprobante = new Comprobante();
                comprobante.setPedidoId(pedido.getId());
                comprobante.setNumero(
                                "COMP-" + System.currentTimeMillis());
                comprobante.setCliente(pedido.getCliente());
                comprobante.setTotal(total);
                comprobante.setFecha(LocalDate.now());

                comprobanteService.guardar(comprobante);

                Notificacion notificacion = new Notificacion();
                notificacion.setPedidoId(pedido.getId());
                notificacion.setDestinatario(pedido.getCliente());
                notificacion.setAsunto("Confirmación del pedido");
                notificacion.setMensaje(
                                "Su pedido de "
                                                + pedido.getProducto()
                                                + " fue registrado correctamente. Total: $"
                                                + total);
                notificacion.setFecha(LocalDate.now());
                notificacion.setEstado("ENVIADA");

                notificacionService.guardar(notificacion);

                System.out.println("Pedido guardado correctamente");
                System.out.println("ID del pedido: " + pedido.getId());
                System.out.println("Total del pedido: $" + total);
        }
}
