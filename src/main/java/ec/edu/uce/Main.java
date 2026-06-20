package ec.edu.uce;

import java.util.List;

import ec.edu.uce.application.service.AlumnoService;
import ec.edu.uce.application.service.MateriaService;
import ec.edu.uce.domain.model.Alumno;
import ec.edu.uce.domain.model.Materia;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private AlumnoService alumnoService;
        @Inject
        private MateriaService materiaService;

        @Override
        public int run(String... args) {

            System.out.println("----Iniciando----");

            /* Alumno a1 = new Alumno();
            a1.setNombre("Joseph Condor");

            Materia m1 = new Materia();
            m1.setNombre("P. Avanzada");
            m1.setNumeroCreditos(4);

            Materia m2 = new Materia();
            m2.setNombre("P. Web");
            m2.setNumeroCreditos(6);

            List<Materia> listaMaterias = List.of(m1, m2);
            a1.setMaterias(listaMaterias);
            this.alumnoService.registrar(a1); */
            //Este debemos setear ambos datos no como en la relacion anterior
            /* Materia m3 = new Materia();
            m3.setNombre("P. Distribuida");
            m3.setNumeroCreditos(8);

            Alumno a2 = new Alumno();
            a2.setNombre("David");
            a2.setMaterias(List.of(m3));

            Alumno a3 = new Alumno();
            a3.setNombre("Carlos");
            a2.setMaterias(List.of(m3));

            m3.setAlumnos(List.of(a2, a3));
            this.materiaService.registrar(m3); */
            
        /* Materia materiaEncontrada = this.materiaService.buscar(4);
            List<Alumno> alumnosInscritos = materiaEncontrada.getAlumnos();
            for (Alumno alumno : alumnosInscritos) {
                System.out.println("- " + alumno.getNombre());
            } */
            Alumno alumnoEncontrado = this.alumnoService.buscar(1);
            System.out.println("Alumno: " + alumnoEncontrado.getNombre());
            List<Materia> materiasTomadas = alumnoEncontrado.getMaterias();
            for (Materia materia : materiasTomadas) {
                System.out.println("- " + materia.getNombre());
            }

            return 0;
        }
    }
}
