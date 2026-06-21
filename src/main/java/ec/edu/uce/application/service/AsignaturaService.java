package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Asignatura;
import ec.edu.uce.domain.repository.AsignaturaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class AsignaturaService {

    @Inject
    private AsignaturaRepository asignaturaRepository;

    public void guardarAsignatura(Asignatura asignatura) {
        this.asignaturaRepository.crear(asignatura);
    }

    public Asignatura buscarAsignatura(Integer id) {
        return this.asignaturaRepository.buscarPorId(id);
    }

    public void actualizarAsignatura(Asignatura asignatura) {
        this.asignaturaRepository.actualizar(asignatura);
    }

    public void eliminarAsignatura(Integer id) {
        this.asignaturaRepository.eliminar(id);
    }
}
