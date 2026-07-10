package com.farmacia.msdetalleventa.controller;

import com.farmacia.msdetalleventa.dto.request.DetalleVentaRequestDTO;
import com.farmacia.msdetalleventa.dto.response.DetalleVentaResponseDTO;
import com.farmacia.msdetalleventa.service.interfaces.DetalleVentaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/detalle-venta")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Tag(name = "Detalle Venta", description = "CRUD de detalles de venta")
public class DetalleVentaController {

    private final DetalleVentaService service;

    @Operation(summary = "Listar todos los detalles de venta")
    @GetMapping
    public ResponseEntity<List<DetalleVentaResponseDTO>>
    listarTodos() {

        return ResponseEntity.ok(
                service.obtenerTodos()
        );
    }

    @Operation(summary = "Obtener un detalle de venta por id")
    @GetMapping("/{id}")
    public ResponseEntity<DetalleVentaResponseDTO>
    obtenerPorId(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                service.obtenerPorId(id)
        );
    }

    @Operation(summary = "Crear un detalle de venta")
    @PostMapping
    public ResponseEntity<DetalleVentaResponseDTO>
    crear(
            @Valid
            @RequestBody
            DetalleVentaRequestDTO dto
    ) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.crearDetalle(dto));
    }

    @Operation(summary = "Crear múltiples detalles de venta en un lote")
    @PostMapping("/lote")
    public ResponseEntity<List<DetalleVentaResponseDTO>>
    crearMultiples(
            @Valid
            @RequestBody
            List<DetalleVentaRequestDTO> detalles
    ) {

        return ResponseEntity.ok(
                service.crearMultiples(detalles)
        );
    }

    @Operation(summary = "Actualizar un detalle de venta existente")
    @PutMapping("/{id}")
    public ResponseEntity<DetalleVentaResponseDTO>
    actualizar(
            @PathVariable Long id,
            @Valid
            @RequestBody
            DetalleVentaRequestDTO dto
    ) {

        return ResponseEntity.ok(
                service.actualizarDetalle(id, dto)
        );
    }

    @Operation(summary = "Eliminar un detalle de venta por id")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>
    eliminar(
            @PathVariable Long id
    ) {

        service.eliminarDetalle(id);

        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Obtener los detalles de una venta específica")
    @GetMapping("/venta/{ventaId}")
    public ResponseEntity<List<DetalleVentaResponseDTO>>
    obtenerPorVenta(
            @PathVariable Long ventaId
    ) {

        return ResponseEntity.ok(
                service.obtenerPorVenta(ventaId)
        );
    }
}
