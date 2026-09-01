package com.ferreteria.inventario;
import com.ferreteria.inventario.model.Producto;
import com.ferreteria.inventario.repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class DataLoader {
    @Bean
    org.springframework.boot.CommandLineRunner init(ProductoRepository repo) {
        return args -> {
            if (repo.count() == 0) {
        repo.save(new Producto(null, "MC001", "Mat. Construcción", "Cementos", "Cemento Polpaico gris 25 kg", "Polpaico", "Saco", 3200, 5990, 80, 20));
        repo.save(new Producto(null, "MC002", "Mat. Construcción", "Cementos", "Cemento Melón blanco 25 kg", "Melón", "Saco", 4100, 7490, 40, 10));
        repo.save(new Producto(null, "MC003", "Mat. Construcción", "Morteros", "Mortero cola cerámica 25 kg", "Volcán", "Saco", 2800, 5200, 50, 15));
        repo.save(new Producto(null, "PT001", "Pinturas", "Látex", "Pintura látex interior 1 galón blanco", "Sipa", "Galón", 5200, 9990, 40, 10));
        repo.save(new Producto(null, "PT002", "Pinturas", "Látex", "Pintura látex interior 4 litros (varios col.)", "Sipa", "Envase 4L", 6800, 12990, 30, 8));
        repo.save(new Producto(null, "PT003", "Pinturas", "Látex", "Pintura látex exterior 1 galón blanco", "Kömex", "Galón", 7200, 13990, 25, 8));
        repo.save(new Producto(null, "HM001", "Herramientas", "Manuales", "Martillo carpintero 500g", "Stanley", "Unidad", 4200, 7990, 20, 5));
        repo.save(new Producto(null, "HM002", "Herramientas", "Manuales", "Alicate universal 8\"", "Stanley", "Unidad", 3800, 7290, 15, 5));
        repo.save(new Producto(null, "HM003", "Herramientas", "Manuales", "Destornillador plano 6x100mm", "Stanley", "Unidad", 900, 1990, 30, 10));
        repo.save(new Producto(null, "GS001", "Gasfitería", "Tuberías", "Cañería PVC 1/2\" x 6m", "Tigre", "Unidad", 2800, 5490, 30, 10));
        repo.save(new Producto(null, "GS002", "Gasfitería", "Tuberías", "Cañería PVC 3/4\" x 6m", "Tigre", "Unidad", 3900, 7490, 25, 8));
        repo.save(new Producto(null, "GS003", "Gasfitería", "Tuberías", "Cañería cobre 1/2\" x 5m", "Codelco", "Unidad", 9500, 17990, 15, 5));
        repo.save(new Producto(null, "EL001", "Electricidad", "Conductores", "Cable unipolar 1.5mm² (por metro)", "Condulac", "Metro", 290, 590, 100, 30));
        repo.save(new Producto(null, "EL002", "Electricidad", "Conductores", "Cable unipolar 2.5mm² (por metro)", "Condulac", "Metro", 390, 790, 100, 30));
        repo.save(new Producto(null, "EL003", "Electricidad", "Conductores", "Cable dúplex paralelo 2x1.5mm² (por metro)", "Condulac", "Metro", 490, 990, 80, 25));
        repo.save(new Producto(null, "TR001", "Tornillería", "Tornillos", "Tornillo autoperf. 8x1\" caja 100 unid.", "Hilti", "Caja", 1500, 2990, 40, 12));
        repo.save(new Producto(null, "TR002", "Tornillería", "Tornillos", "Tornillo madera 4x40mm caja 100 unid.", "Hilti", "Caja", 1200, 2490, 40, 12));
        repo.save(new Producto(null, "TR003", "Tornillería", "Tornillos", "Tornillo volcanita 3.5x25mm caja 200 unid.", "Hilti", "Caja", 1800, 3490, 30, 10));
        repo.save(new Producto(null, "MD001", "Madera", "Pino cepillado", "Pino cepillado 1x3\" x 3m", "Local", "Unidad", 2100, 4290, 40, 12));
        repo.save(new Producto(null, "MD002", "Madera", "Pino cepillado", "Pino cepillado 2x4\" x 3m", "Local", "Unidad", 3800, 7490, 30, 10));
        repo.save(new Producto(null, "MD003", "Madera", "Tableros", "Terciado estructural 18mm 1.22x2.44m", "Arauco", "Plancha", 18000, 34990, 20, 5));
        repo.save(new Producto(null, "SE001", "Seguridad", "EPP", "Casco seguridad blanco", "3M", "Unidad", 3500, 6990, 15, 5));
        repo.save(new Producto(null, "SE002", "Seguridad", "EPP", "Guantes de cuero talla L", "3M", "Par", 1800, 3690, 20, 6));
        repo.save(new Producto(null, "SE003", "Seguridad", "EPP", "Antiparras de seguridad clear", "3M", "Unidad", 1200, 2490, 25, 8));
        repo.save(new Producto(null, "JA001", "Jardín", "Mangueras", "Manguera riego 3/4\" x 25m", "Tigre", "Unidad", 12000, 22990, 6, 2));
        repo.save(new Producto(null, "JA002", "Jardín", "Mangueras", "Manguera expandible 30m", "Bestway", "Unidad", 15000, 28990, 5, 2));
        repo.save(new Producto(null, "JA003", "Jardín", "Mangueras", "Pistola de riego 8 modos", "Bestway", "Unidad", 2800, 5490, 10, 3));
            }
        };
    }
}
