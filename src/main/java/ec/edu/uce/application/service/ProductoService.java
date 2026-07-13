package ec.edu.uce.application.service;

import java.util.List;

import ec.edu.uce.domain.model.Producto;
import ec.edu.uce.domain.model.Reporte;
import ec.edu.uce.interceptores.AuditoriaInter;
import ec.edu.uce.interceptores.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ProductoService {

    public void guardar(Producto producto) {

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo reporteService " + nombreHilo);
        System.out.println("ID:" + Thread.currentThread().threadId());

        producto.persist();
        /*
         * try {
         * Thread.sleep(3000);
         * } catch (Exception e) {
         * 
         * }
         */
    }

    // @MedirTiempo
    @AuditoriaInter
    public void guardarListaProducto(List<Producto> lista) {
        // for (Producto p : lista) {
        // this.guardar(p);

        // }

    }

    @AuditoriaInter
    public void guardarListaProductoParalelo(List<Producto> lista) {
        lista.parallelStream().forEach(pro -> {

            this.guardar(pro);
        });

    }

}
