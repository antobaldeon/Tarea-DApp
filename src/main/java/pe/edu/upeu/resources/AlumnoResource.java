package pe.edu.upeu.resources;

import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import pe.edu.upeu.dtos.AlumnoRequest;
import pe.edu.upeu.dtos.AlumnoResponse;
import pe.edu.upeu.services.AlumnoService;

import java.net.URI;
import java.util.List;
@Path("/api/alumnos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)

public class AlumnoResource {

    private final AlumnoService alumnoService;

    public AlumnoResource(AlumnoService alumnoService) {
        this.alumnoService = alumnoService;
    }

    @GET
    public List<AlumnoResponse> listar() {
        return alumnoService.listar();
    }

    @GET
    @Path("/{id}")
    public AlumnoResponse obtenerPorId(@PathParam("id") Integer id) {
        return alumnoService.obtenerPorId(id);
    }

    @POST
    public Response registrar(@Valid AlumnoRequest request) {
        AlumnoResponse response = alumnoService.registrar(request);
        return Response.created(URI.create("/api/alumnos/" + response.getIdalumno()))
                .entity(response)
                .build();
    }

    @PUT
    @Path("/{id}")
    public AlumnoResponse actualizar(@PathParam("id") Integer id, @Valid AlumnoRequest request) {
        return alumnoService.actualizar(id, request);
    }

    @DELETE
    @Path("/{id}")
    public Response eliminar(@PathParam("id") Integer id) {
        alumnoService.eliminar(id);
        return Response.noContent().build();
    }
}
