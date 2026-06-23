package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.CuentaBancaria;
import ec.edu.uce.domain.repository.CuentaBancariaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class CuentaBancariaService {

    @Inject
    private CuentaBancariaRepository cuentaRepository;

    public void crearCuenta(CuentaBancaria cuenta) {
        System.out.println("Guardando cuenta bancaria: " + cuenta.getNumeroCuenta());
        this.cuentaRepository.insertar(cuenta);
    }

    public CuentaBancaria buscarCuenta(Integer id) {
        return this.cuentaRepository.buscarPorId(id);
    }

    public CuentaBancaria buscarPorNumeroCuenta(String numeroCuenta) {
        return this.cuentaRepository.buscarPorNumero(numeroCuenta);
    }

    public void actualizarCuenta(CuentaBancaria cuenta) {
        this.cuentaRepository.actualizar(cuenta);
    }
}
