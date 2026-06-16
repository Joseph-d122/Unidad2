package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Empleado;
import ec.edu.uce.infrastructure.repository.EmpleadoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class EmpleadoService {

    @Inject
    private EmpleadoRepositoryImpl empleadoRepository;

    @Inject
    private CiudadanoService ciudadanoService;

    public void registrar(Empleado empleado) {
        /* Ciudadano c= new Ciudadano();
        c.setNombre("Alex Soldado");
        c.setFechaNacimiento(LocalDateTime.of(2004,9,8,8,0));
        this.ciudadanoService.registrar(c);
        c.setNombre("Pedro");
        empleado.setCiudadano(c); */
        this.empleadoRepository.insertar(empleado);
        
    }
}
