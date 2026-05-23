package ec.edu.uce;
import java.time.LocalDate;

import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.domain.model.Estudiante;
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
        private EstudianteService estudianteService;

        @Inject
        EntityManager em;
        
        @Override
        @Transactional
        public int run(String... args) {
            
            //em.createNativeQuery("TRUNCATE TABLE estudiante RESTART IDENTITY CASCADE").executeUpdate();
            //System.out.println("Tabla limpiada y secuencia reiniciada a 1.");
            
            System.out.println("Conexion a base de datos exitosa");
            Estudiante estudiante = new Estudiante();
            estudiante.setNombre("Joseph");
            estudiante.setApellido("Condor");
            estudiante.setGenero("M");
            estudiante.setFechaNacimiento(LocalDate.of(2000, 12, 12));

            //Crear
            this.estudianteService.guardarEstudiante(estudiante);
            System.out.println("Estudiante ID asignado: " + estudiante.getId());

            //estudianteService.seleccionarTodos(); 
            estudianteService.consultarPorNombre("Joseph");
            estudianteService.consultarPorCedula("1234567890");
            //Buscar 
            Estudiante estudianteBuscado = this.estudianteService.buscarEstudiante(estudiante.getId());
            System.out.println("Estudiante encontrado: " + estudianteBuscado.getNombre() );
            
            //Actualizar
            estudianteBuscado.setNombre("Daniel");
            estudianteBuscado.setApellido("Lamar");
            this.estudianteService.actualizarEstudiante(estudianteBuscado);
            System.out.println("Estudiante actualizado correctamente en la base de datos.");

            //Eliminar
            this.estudianteService.eliminarEstudiante(estudianteBuscado.getId());
            System.out.println("Estudiante eliminado");

            return 0;
        }
    }
}