package ec.edu.uce;

import java.time.LocalDate;
import ec.edu.uce.application.service.ProfesorService;
import ec.edu.uce.application.service.TarjetaAccesoService;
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
        
        @Inject
        private TarjetaAccesoService tarjetaAccesoService; // Inyectamos tu nuevo servicio

        @Override
        @Transactional
        public int run(String... args) {
            
            System.out.println("--- Conexion a base de datos exitosa ---");

            TarjetaAcceso tarjetaIndependiente = new TarjetaAcceso();
            tarjetaIndependiente.setCodigo("RFID-INDEP-001");
            tarjetaIndependiente.setEstado("INACTIVA");
            
            this.tarjetaAccesoService.guardarTarjeta(tarjetaIndependiente);
            System.out.println("Tarjeta de acceso: " + tarjetaIndependiente.getCodigo());

            TarjetaAcceso tarjetaProfesor = new TarjetaAcceso();
            tarjetaProfesor.setCodigo("RFID-PROF-123");
            tarjetaProfesor.setEstado("ACTIVA");

            Profesor p1 = new Profesor();
            p1.setCedula("1111111111");
            p1.setNombre("Zoila");
            p1.setApellido("Ruiz");
            p1.setGenero("Femenino");
            p1.setEspecialidad("Programacion");
            p1.setFechaDocencia(LocalDate.of(1979, 3, 14));
            p1.setTarjetaAcceso(tarjetaProfesor);
            this.profesorService.guardarProfesor(p1);
            System.out.println("Profesor " + p1.getNombre() + " con tarjeta de acceso: " + p1.getTarjetaAcceso().getCodigo());
            
            return 0;
        }
    }
}