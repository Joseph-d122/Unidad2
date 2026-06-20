package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Alumno;
import ec.edu.uce.domain.repository.AlumnoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class AlumnoService {

    @Inject
    private AlumnoRepository alumnoRepository;

    public void registrar(Alumno alumno) {
        System.out.println("Guardando alumno: " + alumno.getNombre());
        this.alumnoRepository.insertar(alumno);
    }

    public Alumno buscar(Integer id) {
        return this.alumnoRepository.buscarPorId(id);
    }
    
    public void actualizar(Alumno alumno) {
        this.alumnoRepository.actualizar(alumno);
    }
}
