package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Materia;
import ec.edu.uce.domain.repository.MateriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class MateriaService {

    @Inject
    private MateriaRepository materiaRepository;

    public void registrar(Materia materia) {
        System.out.println("Guardando materia: " + materia.getNombre());
        this.materiaRepository.insertar(materia);
    }

    public Materia buscar(Integer id) {
        return this.materiaRepository.buscarPorId(id);
    }
}
