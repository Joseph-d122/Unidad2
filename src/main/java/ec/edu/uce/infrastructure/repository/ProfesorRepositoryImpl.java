package ec.edu.uce.infrastructure.repository;

import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
@Transactional
public class ProfesorRepositoryImpl implements ProfesorRepository {

    @Inject
    private EntityManager em;

    @Override
    public void crearProfe(Profesor profesor) {
        this.em.persist(profesor);
    }

    @Override
    public Profesor buscarPorId(Integer id) {
        return this.em.find(Profesor.class, id);
    }

    @Override
    public void actualizar(Profesor profesor) {
        this.em.merge(profesor);
    }

    @Override
    public void eliminar(Integer id) {
        this.em.remove(this.buscarPorId(id));
    }

    @Override
    public List<Profesor> listar() {
        return this.em.createQuery("SELECT p FROM Profesor p", Profesor.class).getResultList();
    }

    @Override
    public void eliminarTodos() {
        this.em.createQuery("DELETE FROM Profesor").executeUpdate();
    }

    @Override
    public void reiniciarSecuencia() {
        this.em.createNativeQuery("ALTER SEQUENCE seq_profesor RESTART WITH 1").executeUpdate();
    }
}
