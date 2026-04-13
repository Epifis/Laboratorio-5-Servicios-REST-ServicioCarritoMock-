package co.edu.uniandes.csw.mueblesdelosalpes.logica.ejb;

import co.edu.uniandes.csw.mueblesdelosalpes.dto.Oferta;
import co.edu.uniandes.csw.mueblesdelosalpes.logica.interfaces.IServicioOfertaMockLocal;
import java.util.ArrayList;
import java.util.List;
import javax.ejb.Stateless;

/**
 * Implementación mock del servicio de ofertas. Almacena las ofertas en memoria.
 */
@Stateless
public class ServicioOfertaMock implements IServicioOfertaMockLocal {
    
    // Almacenamiento estático para que todas las instancias compartan la misma lista
    private static List<Oferta> ofertas = new ArrayList<Oferta>();
    private static Long siguienteId = 1L;
    
    @Override
    public void agregarOferta(Oferta oferta) {
        if (oferta.getId() == null) {
            oferta.setId(siguienteId++);
        }
        ofertas.add(oferta);
    }
    
    @Override
    public List<Oferta> darOfertas() {
        // Retorna una copia para evitar modificaciones externas
        return new ArrayList<Oferta>(ofertas);
    }
}