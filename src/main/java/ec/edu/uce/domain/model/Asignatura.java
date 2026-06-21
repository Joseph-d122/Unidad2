package ec.edu.uce.domain.model;

import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;

@Entity
@Table(name = "asignatura")
public class Asignatura {

    @Id
    @SequenceGenerator(name = "seq_asignatura_gen", sequenceName = "seq_asignatura", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_asignatura_gen")
    @Column(name = "asig_id")
    private Integer id;

    @Column(name = "asig_nombre")
    private String nombre;

    @ManyToMany(mappedBy = "asignaturas", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Estudiante> estudiantes = new ArrayList<>();

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public void setEstudiantes(List<Estudiante> estudiantes) {
        this.estudiantes = estudiantes;
    }

    
}
