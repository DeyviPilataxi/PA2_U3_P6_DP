package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.infraestructure.repository.EstudianteRepositoryImpl;
import ec.edu.uce.interceptores.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EstudianteService {

    @Inject
    private EstudianteRepositoryImpl estudianteRepositoryImpl;

    @MedirTiempo
    public void crear(Estudiante estudiante) {
        this.estudianteRepositoryImpl.persist(estudiante);
    }

    @MedirTiempo
    public void actualizar(Estudiante estudiante) {
        this.estudianteRepositoryImpl
                .getEntityManager()
                .merge(estudiante);
    }

    @MedirTiempo
    public void eliminar(Integer id) {
        this.estudianteRepositoryImpl.deleteById(id);
    }

    public Estudiante buscarPorId(Integer id) {
        return this.estudianteRepositoryImpl.findById(id);
    }

}