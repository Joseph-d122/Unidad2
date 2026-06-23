package ec.edu.uce.application.service;

import java.time.LocalDateTime;

import ec.edu.uce.domain.model.CuentaBancaria;
import ec.edu.uce.domain.model.Transferencia;
import ec.edu.uce.domain.repository.CuentaBancariaRepository;
import ec.edu.uce.domain.repository.TransferenciaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class TransferenciaService {

    @Inject
    private CuentaBancariaRepository cuentaRepository;

    @Inject
    private TransferenciaRepository transferenciaRepository;

    
    public void realizarTransferencia(String numeroCuentaOrigen, String numeroCuentaDestino, Double monto) {
        
        
        CuentaBancaria cuentaOrigen = this.cuentaRepository.buscarPorNumero(numeroCuentaOrigen);
        CuentaBancaria cuentaDestino = this.cuentaRepository.buscarPorNumero(numeroCuentaDestino);

        if (cuentaOrigen.getSaldo() < monto) {
            throw new RuntimeException("Saldo insuficiente en la cuenta de origen.");
        }

        cuentaOrigen.setSaldo(cuentaOrigen.getSaldo() - monto);
        cuentaDestino.setSaldo(cuentaDestino.getSaldo() + monto);

        this.cuentaRepository.actualizar(cuentaOrigen); 
        this.cuentaRepository.actualizar(cuentaDestino);

        Transferencia transferencia = new Transferencia();
        transferencia.setMonto(monto);
        transferencia.setFecha(LocalDateTime.now());
        transferencia.setCuentaOrigen(cuentaOrigen);
        transferencia.setCuentaDestino(cuentaDestino);
        
        this.transferenciaRepository.insertar(transferencia);
        
        System.out.println("Transferencia completada con éxito.");
    }
}
