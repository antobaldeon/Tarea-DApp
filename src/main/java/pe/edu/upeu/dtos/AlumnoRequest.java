package pe.edu.upeu.dtos;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import pe.edu.upeu.entities.EscuelaEntity;

import java.time.LocalDate;

public class AlumnoRequest {

    @NotBlank(message = "El dni es obligatorio")
    @Size(min = 8 ,max = 8, message = "El dni debe tener 8 caracteres")
    private String dni;

    @NotBlank(message = "El Apellido es obligatorio")
    @Size(max = 40, message = "El apellido no debe exceder 120 caracteres")
    private String apellidos;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 40, message = "El nombre no debe exceder 120 caracteres")
    private String nombres;

    private LocalDate fechaNac;
    private String direccion;
    private String telefono;
    private String correo;

    @NotNull(message = "La escuela es obligatoria")
    private Integer escuelaId;

    public AlumnoRequest() {
    }

    public AlumnoRequest(String dni, String apellidos, String nombres, LocalDate fechaNac, String direccion, String telefono, String correo, Integer escuelaId) {
        this.dni = dni;
        this.apellidos = apellidos;
        this.nombres = nombres;
        this.fechaNac = fechaNac;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
        this.escuelaId = escuelaId;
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

    public Integer getEscuelaId() {
        return escuelaId;
    }

    public void setEscuelaId(Integer escuelaId) {
        this.escuelaId = escuelaId;
    }
}
