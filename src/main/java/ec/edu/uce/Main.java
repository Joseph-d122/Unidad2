package ec.edu.uce;

import java.time.LocalDate;
import ec.edu.uce.application.service.ProfesorService;
import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.model.TarjetaAcceso;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@QuarkusMain
public class Main {
 
    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private ProfesorService profesorService;
        
        @Override
        @Transactional
        public int run(String... args) {
            
            System.out.println("Conexion a base de datos exitosa\n");

            TarjetaAcceso tarjeta1 = new TarjetaAcceso();
            tarjeta1.setCodigo("RFID-98765A");
            tarjeta1.setEstado("ACTIVA");

            Profesor p1 = new Profesor();
            p1.setCedula("1111111111");
            p1.setNombre("Zoila");
            p1.setApellido("Ruiz");
            p1.setGenero("Femenino");
            p1.setEspecialidad("Programacion");
            p1.setFechaDocencia(LocalDate.of(1979, 3, 14));
            
            p1.setTarjetaAcceso(tarjeta1);
            this.profesorService.guardarProfesor(p1);
            
            System.out.println("Profesor guardado " + p1.getNombre() + " con su tarjeta de acceso " + p1.getTarjetaAcceso().getCodigo());
            return 0;
        }
    }
}