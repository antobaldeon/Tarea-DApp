package pe.edu.upeu.entities;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "escuela")
public class EscuelaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 20, nullable = false)
    private String nombre;

    @OneToMany(mappedBy = "escuela")
    private List<AlumnoEntity> alumnos;

    public EscuelaEntity(Integer id, String nombre, List<AlumnoEntity> alumnos) {
        this.id = id;
        this.nombre = nombre;
        this.alumnos = alumnos;
    }

    public EscuelaEntity() {

    }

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

    public List<AlumnoEntity> getAlumnos() {
        return alumnos;
    }

    public void setAlumnos(List<AlumnoEntity> alumnos) {
        this.alumnos = alumnos;
    }
}
