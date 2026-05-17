package void_cine.inventory_catalogo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import void_cine.inventory_catalogo.Model.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long>{
}
