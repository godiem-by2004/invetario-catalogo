package void_cine.inventory_catalogo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import void_cine.inventory_catalogo.Model.Inventario;
import void_cine.inventory_catalogo.Repository.InventarioRepository;

@Service
@RequiredArgsConstructor

public class InventarioService {
    private final InventarioRepository Repository;

    public Inventario crearItem(Inventario item) {
        return Repository.save(item);
    }

    public List<Inventario> listarTodo() {
        return Repository.findAll();
    }

    @Transactional
    public void reducirStock(Long id, Integer quantity) {
        Inventario item = Repository.findById(id).orElseThrow(() -> new RuntimeException("Producto no encontrado en Inventario"));

        if (item.getStockContable() < quantity) {
            throw new RuntimeException("Stock insuficiente para: " + item.getItemNombre());
        }

        item.setStockContable(item.getStockContable() - quantity);
        Repository.save(item);
    }
}
