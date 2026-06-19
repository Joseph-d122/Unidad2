package ec.edu.uce;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Pago;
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

        @Override
        @Transactional
        public int run(String... args) {
            
            System.out.println("--- Inicio de prueba: Relación 1:N Estudiante-Pago ---");

            Estudiante e1 = new Estudiante();
            e1.setNombre("Joseph");
            e1.setApellido("Condor");
            e1.setGenero("Masculino");
            e1.setFechaNacimiento(LocalDate.of(2000, 12, 12));

            Pago pago1 = new Pago();
            pago1.setMonto(15.50);
            pago1.setConcepto("Especie Valorada - Certificado Notas");
            pago1.setFecha(LocalDate.now());
            pago1.setEstudiante(e1); 

            Pago pago2 = new Pago();
            pago2.setMonto(3.00);
            pago2.setConcepto("Multa de Biblioteca");
            pago2.setFecha(LocalDate.now());
            pago2.setEstudiante(e1);

            // Construimos la lista y se la asignamos al estudiante como hicimos en clases
            List<Pago> listaPagos = new ArrayList<>();
            listaPagos.add(pago1);
            listaPagos.add(pago2);
            
            e1.setPagos(listaPagos); //setiamos la lista de pagos al estudiante
            this.estudianteService.guardarEstudiante(e1);
            
            System.out.println("Estudiante: "+ e1.getApellido()+ " "+ e1.getNombre());
            System.out.println("Total a pagar: "+ e1.getPagos().size());
            
            return 0;
        }
    }
}