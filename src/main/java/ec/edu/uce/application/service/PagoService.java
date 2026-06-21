package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Pago;
import ec.edu.uce.domain.repository.PagoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class PagoService {

    @Inject
    private PagoRepository pagoRepository;

    public void guardarPago(Pago pago) {
        this.pagoRepository.crear(pago);
    }

    public Pago buscarPago(Integer id) {
        return this.pagoRepository.buscarPorId(id);
    }

    public void actualizarPago(Pago pago) {
        this.pagoRepository.actualizar(pago);
    }

    public void eliminarPago(Integer id) {
        this.pagoRepository.eliminar(id);
    }
}
