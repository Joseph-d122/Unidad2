package ec.edu.uce;

import java.util.List;
import ec.edu.uce.application.service.AsignaturaService;
import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.domain.model.Asignatura;
import ec.edu.uce.domain.model.Estudiante;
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
        private EstudianteService estudianteService;

        @Inject
        private AsignaturaService asignaturaService;

        @Override
        @Transactional
        public int run(String... args) {

            System.out.println("--- Inicio de prueba: Relación N:M Estudiante-Asignatura ---");

            Estudiante e1 = new Estudiante();
            e1.setNombre("Joseph");
            e1.setApellido("Condor");

            Asignatura asig1 = new Asignatura();
            asig1.setNombre("P. Avanzada");

            Asignatura asig2 = new Asignatura();
            asig2.setNombre("Metodologia");

            Asignatura asig3 = new Asignatura();
            asig3.setNombre("Optimizacion");

            List<Asignatura> listaAsignaturas = List.of(asig1, asig2, asig3);
            e1.setAsignaturas(listaAsignaturas);
            this.estudianteService.guardarEstudiante(e1);

            Asignatura asig4 = new Asignatura();
            asig4.setNombre("Inteligencia Artificial");

            Estudiante e2 = new Estudiante();
            e2.setNombre("David");
            e2.setAsignaturas(List.of(asig4));

            asig4.setEstudiantes(List.of(e1, e2));
            this.asignaturaService.guardarAsignatura(asig4);

            Asignatura asignaturaEncontrada = this.asignaturaService.buscarAsignatura(2);
            System.out.println("Asignatura: " + asignaturaEncontrada.getNombre());
            List<Estudiante> estudiantesInscritos = asignaturaEncontrada.getEstudiantes();
            
            for (Estudiante estudiante : estudiantesInscritos) {
                System.out.println("- " + estudiante.getNombre());
            }
            

            Estudiante estudianteEncontrado = this.estudianteService.buscarEstudiante(1);
            System.out.println("Estudiante: " + estudianteEncontrado.getNombre());
            List<Asignatura> materiasTomadas = estudianteEncontrado.getAsignaturas();
            
            for (Asignatura asignatura : materiasTomadas) {
                System.out.println("- " + asignatura.getNombre());
            }

            return 0;
        }
    }
}