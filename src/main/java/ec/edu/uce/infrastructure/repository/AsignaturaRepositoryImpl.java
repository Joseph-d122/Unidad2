package ec.edu.uce.infrastructure.repository;

import ec.edu.uce.domain.model.Asignatura;
import ec.edu.uce.domain.repository.AsignaturaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AsignaturaRepositoryImpl implements AsignaturaRepository {

    @Inject
    private EntityManager em;

    @Override
    public void crear(Asignatura asignatura) {
        this.em.persist(asignatura);
    }

    @Override
    public Asignatura buscarPorId(Integer id) {
        return this.em.find(Asignatura.class, id);
    }

    @Override
    public void actualizar(Asignatura asignatura) {
        this.em.merge(asignatura);
    }

    @Override
    public void eliminar(Integer id) {
        this.em.remove(this.buscarPorId(id));
    }
}
