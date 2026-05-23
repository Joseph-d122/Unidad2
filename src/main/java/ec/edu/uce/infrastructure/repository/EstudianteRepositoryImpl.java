package ec.edu.uce.infrastructure.repository;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional //esta anotacion es para que el contenedor se encargue de manejar las transacciones, es decir, que cuando se ejecute un metodo de esta clase, el contenedor se encargue de abrir una transaccion, ejecutar el metodo
public class EstudianteRepositoryImpl implements EstudianteRepository {

    //Principal que gestiona e implementa url (CRUD) de la clase Estudiante
    @Inject
    //esta nos la provee el contenedor para que el pueda inyectar el EntityManager
    private EntityManager em;
    @Override
    public void crearEstudiante(Estudiante estudiante) {
        this.em.persist(estudiante);  //persist es el metodo que se encarga de insertar un nuevo registro en la base de datos
    }

    @Override
    public Estudiante seleccionarPorId(Integer id) {
       //find recibe dos atributos, el primero es la clase del objeto que queremos buscar y el segundo es el id del objeto que queremos buscar
       return this.em.find(Estudiante.class, id); 
    }

    @Override
    public void actualizar(Estudiante estudiante) {
       //cuando hago merge si o si debe tener el id del estudiante, porque si no seria un persist y no un merge
        this.em.merge(estudiante); //merge es el metodo que se encarga de actualizar un registro en la base de datos
    }

    @Override
    public void eliminar(Integer id) {
        this.em.remove(this.seleccionarPorId(id)); //remove es el metodo que se encarga de eliminar un registro en la base de datos, pero para eliminar un registro primero debo buscarlo, por eso llamo al metodo seleccionarPorId
    }

    @Override
    public java.util.List<Estudiante> seleccionarTodos() {
      //esta consulta es una consulta JPQL, que es un lenguaje de consultas orientado a objetos, que se utiliza para consultar entidades en lugar de tablas, por eso se utiliza el nombre de la clase (Estudiante) en lugar del nombre de la tabla (estudiante)   
    TypedQuery<Estudiante> miQuery = this.em.createQuery("SELECT e FROM Estudiante e", Estudiante.class);
    return miQuery.getResultList();
    }

    @Override
    public java.util.List<Estudiante> seleccionarPorNombre(String nombre) {
        TypedQuery<Estudiante> miQuery = this.em.createQuery("SELECT e FROM Estudiante e WHERE e.nombre = :nombre1", Estudiante.class);
        miQuery.setParameter("nombre1", nombre);
        return miQuery.getResultList();
    }

    @Override
    public Estudiante seleccionarPorCedula(String cedula) {
        TypedQuery<Estudiante> miQuery = this.em.createQuery("SELECT e FROM Estudiante e WHERE e.cedula = :cedula1", Estudiante.class);
        miQuery.setParameter("cedula1", cedula);
        //return miQuery.getSingleResult(); //Se debe utilizar en este caso de esperar un solo resultado    
        //return miQuery.getResultList().getFirst(); //Da el primer resultado de la lista, pero si no hay resultados lanza una excepcion, por eso es mejor utilizar el getResultList y luego obtener el primer elemento de la lista
        //return miQuery.getResultList().getLast(); //Da el ultimo resultado de la lista, pero si no hay resultados lanza una excepcion, por eso es mejor utilizar el getResultList y luego obtener el primer elemento de la lista
        return miQuery.getResultList().get(0);  //si hay mas de dos registros
    }
}
