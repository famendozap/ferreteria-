package com.ferreteria.inventario.controller;
import com.ferreteria.inventario.model.Producto;
import com.ferreteria.inventario.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@Tag(name = "Productos", description = "Catalogo de productos y control de stock de la ferreteria")
@RestController
@RequestMapping("/productos")
public class ProductoController {
    @Autowired
    private ProductoService service;

    @Operation(summary = "Listar catalogo completo")
    @GetMapping("/listar")
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @Operation(summary = "Buscar producto por ID")
    @GetMapping("/id/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id).<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(404).body("Producto no encontrado"));
    }

    @Operation(summary = "Buscar producto por codigo (SKU)")
    @GetMapping("/codigo/{codigo}")
    public ResponseEntity<?> buscarPorCodigo(@PathVariable String codigo) {
        return service.buscarPorCodigo(codigo).<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(404).body("Producto no encontrado"));
    }

    @Operation(summary = "Filtrar por categoria")
    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<?> buscarPorCategoria(@PathVariable String categoria) {
        return ResponseEntity.ok(service.buscarPorCategoria(categoria));
    }

    @Operation(summary = "Buscar por nombre (texto libre)")
    @GetMapping("/buscar/{nombre}")
    public ResponseEntity<?> buscarPorNombre(@PathVariable String nombre) {
        return ResponseEntity.ok(service.buscarPorNombre(nombre));
    }

    @Operation(summary = "Productos con stock bajo", description = "Lista los productos cuyo stock esta en o por debajo del stock minimo. Usado para las alertas de reposicion.")
    @GetMapping("/stock-bajo")
    public ResponseEntity<?> conStockBajo() {
        return ResponseEntity.ok(service.conStockBajo());
    }

    @Operation(summary = "Agregar producto al catalogo")
    @PostMapping("/agregar")
    public ResponseEntity<String> agregar(@Valid @RequestBody Producto producto) {
        service.guardar(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body("Producto agregado correctamente");
    }

    @Operation(summary = "Actualizar producto")
    @PutMapping("/actualizar/{id}")
    public ResponseEntity<String> actualizar(@PathVariable Integer id, @Valid @RequestBody Producto producto) {
        return service.actualizar(id, producto).map(p -> ResponseEntity.ok("Producto actualizado correctamente"))
                .orElse(ResponseEntity.status(404).body("Producto no encontrado"));
    }

    @Operation(summary = "Descontar stock", description = "Usado por el microservicio de Pedidos al confirmar una compra.")
    @PatchMapping("/descontar-stock/{codigo}/{cantidad}")
    public ResponseEntity<?> descontarStock(@PathVariable String codigo, @PathVariable Integer cantidad) {
        return service.descontarStock(codigo, cantidad).<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(404).body("Producto no encontrado"));
    }

    @Operation(summary = "Eliminar producto")
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Integer id) {
        if (service.eliminar(id)) return ResponseEntity.ok("Producto eliminado correctamente");
        return ResponseEntity.status(404).body("Producto no encontrado");
    }
}
