package pe.edu.upeu.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import pe.edu.upeu.entities.AlumnoEntity;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class AlumnoRepository implements PanacheRepository<AlumnoEntity> {
    public List<AlumnoEntity> listarTodos() {
        return listAll();
    }
    public Optional<AlumnoEntity> buscarPorId(Integer id) {
        return findByIdOptional(id.longValue());
    }
    public List<AlumnoEntity> buscarPorApellido(String apellido) {
        return find( "lower(apellidos) like lower(?1)", "%" + apellido + "%").list();
    }
}
