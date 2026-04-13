package co.edu.uniandes.csw.mueblesdelosalpes.logica.interfaces;

import co.edu.uniandes.csw.mueblesdelosalpes.dto.Oferta;
import java.util.List;
import javax.ejb.Local;

/**
 * Interfaz local del servicio de ofertas.
 */
@Local
public interface IServicioOfertaMockLocal {
    
    /**
     * Agrega una nueva oferta.
     * @param oferta La oferta a agregar.
     */
    void agregarOferta(Oferta oferta);
    
    /**
     * Retorna todas las ofertas registradas.
     * @return Lista de ofertas.
     */
    List<Oferta> darOfertas();
}