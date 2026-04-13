package co.edu.uniandes.csw.mueblesdelosalpes.servicios;

import co.edu.uniandes.csw.mueblesdelosalpes.dto.Oferta;
import co.edu.uniandes.csw.mueblesdelosalpes.logica.interfaces.IServicioOfertaMockLocal;
import java.util.List;
import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

/**
 * Servicio REST para gestionar ofertas.
 * URL base: /webresources/oferta
 */
@Path("/oferta")
@Stateless
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class OfertaService {
    
    @EJB
    private IServicioOfertaMockLocal ofertaEjb;
    
    /**
     * GET /ofertas -> Retorna la lista de todas las ofertas.
     */
    @GET
    @Path("/ofertas")
    public List<Oferta> getOfertas() {
        return ofertaEjb.darOfertas();
    }
    
    /**
     * POST /ofertas -> Agrega una nueva oferta.
     * Recibe un objeto Oferta en el cuerpo de la petición.
     */
    @POST
    @Path("/ofertas")
    public Response agregarOferta(Oferta oferta) {
        ofertaEjb.agregarOferta(oferta);
        // Retorna 201 Created con la oferta agregada (incluyendo el ID asignado)
        return Response.status(Response.Status.CREATED).entity(oferta).build();
    }
}