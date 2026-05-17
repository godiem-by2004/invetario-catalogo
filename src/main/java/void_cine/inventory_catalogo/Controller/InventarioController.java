package void_cine.inventory_catalogo.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import void_cine.inventory_catalogo.Model.Inventario;
import void_cine.inventory_catalogo.Service.InventarioService;

@RestController
@RequestMapping("/api/inventario")
@RequiredArgsConstructor
public class InventarioController {
    
    private final InventarioService service;

    @PostMapping
    public ResponseEntity<Inventario> crear(@RequestBody Inventario item) {
        return ResponseEntity.ok(service.crearItem(item));
    }

    @GetMapping
    public List<Inventario> listar() {
        return service.listarTodo();
    }

    @PutMapping("/{id}/reducir")
    public void reducir(@PathVariable Long id, @RequestParam Integer quantity) {
        service.reducirStock(id, quantity);
    }
}
