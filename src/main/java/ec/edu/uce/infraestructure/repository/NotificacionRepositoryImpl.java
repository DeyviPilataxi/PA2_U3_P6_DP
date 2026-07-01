package ec.edu.uce.infraestructure.repository;

import ec.edu.uce.domain.model.Notificacion;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class NotificacionRepositoryImpl
        implements PanacheRepositoryBase<Notificacion, Integer> {

}