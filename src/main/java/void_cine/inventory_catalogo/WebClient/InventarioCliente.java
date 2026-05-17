package void_cine.inventory_catalogo.WebClient;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

public interface InventarioCliente {
    @PutMapping("/api/inventory/{id}/reduce")
    static
    void descontar(@PathVariable("id") Long id, 
    @RequestParam("quantity") Integer quantity) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'descontar'");
    }
}
