package ec.edu.uce.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "tarjeta_acceso")
public class TarjetaAcceso {

    @SequenceGenerator(name = "seq_tarjeta_generador", sequenceName = "seq_tarjeta", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_tarjeta_generador")
    @Id
    @Column(name = "tarj_id")
    private Integer id;

    @Column(name = "tarj_codigo", unique = true)
    private String codigo;

    @Column(name = "tarj_estado")
    private String estado; 

    public TarjetaAcceso() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
