package ec.edu.uce;

import java.time.LocalDateTime;

import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.domain.model.Ciudadano;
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
        EntityManager em;

        @Override
        @Transactional
        public int run(String... args) {


             Ciudadano ciudadano = new Ciudadano();
            ciudadano.setNombre("Edison Cayambe");
            ciudadano.setFechaNacimiento(LocalDateTime.of(1990, 5, 20, 8, 30));

            this.ciudadanoService.registrarCiudadano(ciudadano);
             System.out.println("Ciudadano insertado con éxito. ID Asignado: " + ciudadano.getId());

            return 0;
        }
    }
}
