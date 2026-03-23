package pe.edu.upeu.entities;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "alumno")
public class AlumnoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idalumno;

    @Column(length = 8, nullable = false)
    private String dni;

    @Column(length = 40, nullable = false)
    private String apellidos;

    @Column(length = 40, nullable = false)
    private String nombres;

    @Column(name = "fecha_nac")
    private LocalDate fechaNac;

    private String direccion;
    private String telefono;
    private String correo;

    @ManyToOne
    @JoinColumn(name = "escuela_id")
    private EscuelaEntity escuela;

    public AlumnoEntity() {
    }

    public AlumnoEntity(Integer idalumno, String dni, String apellidos, String nombres, LocalDate fechaNac, String direccion, String telefono, String correo, EscuelaEntity escuela) {
        this.idalumno = idalumno;
        this.dni = dni;
        this.apellidos = apellidos;
        this.nombres = nombres;
        this.fechaNac = fechaNac;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
        this.escuela = escuela;
    }

    public Integer getIdalumno() {
        return idalumno;
    }

    public void setIdalumno(Integer idalumno) {
        this.idalumno = idalumno;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public LocalDate getFechaNac() {
        return fechaNac;
    }

    public void setFechaNac(LocalDate fechaNac) {
        this.fechaNac = fechaNac;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public EscuelaEntity getEscuela() {
        return escuela;
    }

    public void setEscuela(EscuelaEntity escuela) {
        this.escuela = escuela;
    }
}
