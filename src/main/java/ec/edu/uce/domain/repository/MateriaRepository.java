package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Materia;

public interface MateriaRepository {

    void insertar(Materia materia);

    Materia buscarPorId(Integer id);
}
