package ec.edu.uce.infrastructure.repository;

import ec.edu.uce.domain.model.CuentaBancaria;
import ec.edu.uce.domain.repository.CuentaBancariaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class CuentaBancariaRepositoryImpl implements CuentaBancariaRepository {

    @Inject
    private EntityManager em;

    @Override
    public void insertar(CuentaBancaria cuenta) {
        this.em.persist(cuenta);
    }

    @Override
    public CuentaBancaria buscarPorId(Integer id) {
        return this.em.find(CuentaBancaria.class, id);
    }

    @Override
    public void actualizar(CuentaBancaria cuenta) {
        this.em.merge(cuenta);
    }
}
