package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Asignatura;

public interface AsignaturaRepository {
    
    public void crear(Asignatura asignatura);
    
    public Asignatura buscarPorId(Integer id);
    
    public void actualizar(Asignatura asignatura);
    
    public void eliminar(Integer id);
    
}
