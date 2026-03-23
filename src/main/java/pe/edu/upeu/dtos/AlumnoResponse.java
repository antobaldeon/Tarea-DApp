package pe.edu.upeu.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class AlumnoResponse {

    private Integer idalumno;
    private String dni;
    private String apellidos;
    private String nombres;
    private LocalDate fechaNac;
    private String escuelaNombre;

    public AlumnoResponse() {
    }

    public AlumnoResponse(Integer idalumno, String dni, String apellidos, String nombres, LocalDate fechaNac, String escuelaNombre) {
        this.idalumno = idalumno;
        this.dni = dni;
        this.apellidos = apellidos;
        this.nombres = nombres;
        this.fechaNac = fechaNac;
        this.escuelaNombre = escuelaNombre;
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

    public String getEscuelaNombre() {
        return escuelaNombre;
    }

    public void setEscuelaNombre(String escuelaNombre) {
        this.escuelaNombre = escuelaNombre;
    }
}
