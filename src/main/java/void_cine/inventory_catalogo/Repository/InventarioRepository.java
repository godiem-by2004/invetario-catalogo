package void_cine.inventory_catalogo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import void_cine.inventory_catalogo.Model.Inventario;

@Repository
public interface InventarioRepository extends JpaRepository<Inventario, Long> {
}
