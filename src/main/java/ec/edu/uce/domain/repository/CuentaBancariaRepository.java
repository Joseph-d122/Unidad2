package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.CuentaBancaria;

public interface CuentaBancariaRepository {

    void insertar(CuentaBancaria cuenta);

    CuentaBancaria buscarPorId(Integer id);

    CuentaBancaria buscarPorNumero(String numeroCuenta);

    void actualizar(CuentaBancaria cuenta);
}
