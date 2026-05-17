package void_cine.inventory_catalogo.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Inventario")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Inventario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "item_nombre", nullable = false, length = 100)
    private String itemNombre;

    @Column(name = "stock_contable", nullable = false)
    private Integer stockContable;

    @Column(name = "unidad", nullable = true)
    private String unidad;
}