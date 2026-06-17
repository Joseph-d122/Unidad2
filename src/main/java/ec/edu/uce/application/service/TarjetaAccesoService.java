package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.TarjetaAcceso;
import ec.edu.uce.domain.repository.TarjetaAccesoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class TarjetaAccesoService {

    @Inject
    private TarjetaAccesoRepository tarjetaAccesoRepository;

    public void guardarTarjeta(TarjetaAcceso tarjeta) {
        this.tarjetaAccesoRepository.crear(tarjeta);
    }

    public TarjetaAcceso buscarTarjeta(Integer id) {
        return this.tarjetaAccesoRepository.buscarPorId(id);
    }

    public void actualizarTarjeta(TarjetaAcceso tarjeta) {
        this.tarjetaAccesoRepository.actualizar(tarjeta);
    }

    public void eliminarTarjeta(Integer id) {
        this.tarjetaAccesoRepository.eliminar(id);
    }
}