package pe.edu.upeu.errors;

public class AlumnoNotFoundException extends RuntimeException {
    public AlumnoNotFoundException(Integer id) {
        super("No existe el producto con id: " + id);

    }
}
