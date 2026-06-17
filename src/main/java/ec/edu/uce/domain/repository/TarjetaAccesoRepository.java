package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.TarjetaAcceso;

public interface TarjetaAccesoRepository {
    
    public void crear(TarjetaAcceso tarjeta);
    
    public TarjetaAcceso buscarPorId(Integer id);
    
    public void actualizar(TarjetaAcceso tarjeta);
    
    public void eliminar(Integer id);
    
}
