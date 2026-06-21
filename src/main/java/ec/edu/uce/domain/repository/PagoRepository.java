package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Pago;

public interface PagoRepository {
    
    public void crear(Pago pago);
    
    public Pago buscarPorId(Integer id);
    
    public void actualizar(Pago pago);
    
    public void eliminar(Integer id);
    
}
