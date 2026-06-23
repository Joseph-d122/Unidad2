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

    
    public void realizarTransferencia(Integer idOrigen, Integer idDestino, Double monto) {
       
        CuentaBancaria cuentaOrigen = this.cuentaRepository.buscarPorId(idOrigen);
        CuentaBancaria cuentaDestino = this.cuentaRepository.buscarPorId(idDestino);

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

        System.out.println("Transferencia realizada con exito");
    }
}
