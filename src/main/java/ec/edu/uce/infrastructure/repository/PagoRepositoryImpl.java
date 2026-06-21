package ec.edu.uce.infrastructure.repository;

import ec.edu.uce.domain.model.Pago;
import ec.edu.uce.domain.repository.PagoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PagoRepositoryImpl implements PagoRepository {

    @Inject
    private EntityManager em;

    @Override
    public void crear(Pago pago) {
        this.em.persist(pago);
    }

    @Override
    public Pago buscarPorId(Integer id) {
        return this.em.find(Pago.class, id);
    }

    @Override
    public void actualizar(Pago pago) {
        this.em.merge(pago);
    }

    @Override
    public void eliminar(Integer id) {
        this.em.remove(this.buscarPorId(id));
    }
}
