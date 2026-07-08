package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Auditoria;
import ec.edu.uce.infraestructure.repository.AuditoriaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AuditoriaService {

    @Inject
    private AuditoriaRepositoryImpl auditoriaRepositoryImpl;

    public void guardar(Auditoria auditoria) {
        this.auditoriaRepositoryImpl.persist(auditoria);
    }

}