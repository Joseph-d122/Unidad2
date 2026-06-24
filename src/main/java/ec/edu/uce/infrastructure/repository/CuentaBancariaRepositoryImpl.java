package ec.edu.uce.infrastructure.repository;

import java.util.List;

import ec.edu.uce.domain.model.CuentaBancaria;
import ec.edu.uce.domain.repository.CuentaBancariaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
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
    public CuentaBancaria buscarPorNumero(String numeroCuenta){
        TypedQuery<CuentaBancaria> myQuery = this.em.createQuery( "SELECT c FROM CuentaBancaria c WHERE c.numeroCuenta = :numero", CuentaBancaria.class);
        myQuery.setParameter("numero", numeroCuenta);
        List<CuentaBancaria> resultados = myQuery.getResultList();
        if (resultados.isEmpty()) {
            return null; 
        }
        return resultados.get(0);
    }

    @Override
    public void actualizar(CuentaBancaria cuenta) {
        this.em.merge(cuenta);
    }
}
