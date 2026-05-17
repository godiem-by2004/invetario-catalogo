package void_cine.inventory_catalogo.Service;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import void_cine.inventory_catalogo.Model.Producto;
import void_cine.inventory_catalogo.Repository.ProductoRepository;
import void_cine.inventory_catalogo.WebClient.InventarioCliente;

@Service
@RequiredArgsConstructor
public class ConcessionService {
    private final ProductoRepository productoRepository;
    private final InventarioCliente InventarioCliente;

    // MÉTODO PARA CREAR PRODUCTO DE VENTA (Ej: Combo 1)
    public Producto guardarProducto(Producto producto) {
        return productoRepository.save(producto);
    }

    // MÉTODO PARA VENDER Y DESCONTAR
    public String realizarVenta(Long productoId, Integer cantidad) {
        Producto p = productoRepository.findById(productoId)
            .orElseThrow(() -> new RuntimeException("Producto no existe"));

        // Llamada remota
        void_cine.inventory_catalogo.WebClient.InventarioCliente.descontar(p.getId(), cantidad);

        return "Venta realizada: " + p.getNombre() + " x" + cantidad;
    }
}
