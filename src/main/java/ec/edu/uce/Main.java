package ec.edu.uce;

import java.time.LocalDateTime;

import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.EmpleadoService;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Empleado;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@QuarkusMain
public class Main {

    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private CiudadanoService ciudadanoService;

        @Inject
        private EmpleadoService empleadoService;

        @Inject
        EntityManager em;

        @Override
        @Transactional
        public int run(String... args) {


            /* Ciudadano ciudadano1 = new Ciudadano();
            ciudadano1.setNombre("Edison Cayambe");
            ciudadano1.setFechaNacimiento(LocalDateTime.of(1990, 5, 20, 8, 30));
 */

            Ciudadano ciudadano2 = new Ciudadano();
            ciudadano2.setNombre("Nueva Transaccion");
            ciudadano2.setFechaNacimiento(LocalDateTime.of(1988, 4, 15, 8, 30));
            //this.ciudadanoService.registrar(ciudadano2);
            

            Empleado empleado = new Empleado();
            empleado.setCiudadano(ciudadano2);
            empleado.setFechaIngreso(LocalDateTime.of(2018, 12, 24, 12, 15));
            empleado.setSalario(null);
            this.empleadoService.registrar(empleado);

            //El main no debe ser transaccional
            return 0;
        }
    }
}
