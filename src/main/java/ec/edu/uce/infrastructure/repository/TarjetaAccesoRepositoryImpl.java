package ec.edu.uce.infrastructure.repository;

import ec.edu.uce.domain.model.TarjetaAcceso;
import ec.edu.uce.domain.repository.TarjetaAccesoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class TarjetaAccesoRepositoryImpl implements TarjetaAccesoRepository {

    @Inject
    private EntityManager em;

    @Override
    public void crear(TarjetaAcceso tarjeta) {
        this.em.persist(tarjeta);
    }

    @Override
    public TarjetaAcceso buscarPorId(Integer id) {
        return this.em.find(TarjetaAcceso.class, id);
    }

    @Override
    public void actualizar(TarjetaAcceso tarjeta) {
        this.em.merge(tarjeta);
    }

    @Override
    public void eliminar(Integer id) {
        // Primero buscamos la entidad por ID y luego la removemos
        this.em.remove(this.buscarPorId(id));
    }
}
