package com.farmacia.msdetalleventa.config;

import com.farmacia.msdetalleventa.model.DetalleVenta;
import com.farmacia.msdetalleventa.repository.DetalleVentaRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Carga datos iniciales de ejemplo solo si la tabla detalle_venta
 * está vacía. Evita duplicar registros en cada arranque.
 */
@Component
@Slf4j
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final DetalleVentaRepository repository;

    @Override
    public void run(String... args) {

        if (repository.count() > 0) {
            log.info(
                    "DataInitializer: ya existen {} registros, no se cargan datos de ejemplo",
                    repository.count()
            );
            return;
        }

        log.info("DataInitializer: cargando datos de ejemplo en detalle_venta");

        List<DetalleVenta> ejemplos = List.of(
                DetalleVenta.builder()
                        .ventaId(1L)
                        .medicamentoId(101L)
                        .cantidad(2)
                        .precioUnitario(1500.0)
                        .build(),
                DetalleVenta.builder()
                        .ventaId(1L)
                        .medicamentoId(102L)
                        .cantidad(1)
                        .precioUnitario(3200.0)
                        .build(),
                DetalleVenta.builder()
                        .ventaId(2L)
                        .medicamentoId(103L)
                        .cantidad(5)
                        .precioUnitario(890.0)
                        .build()
        );

        repository.saveAll(ejemplos);

        log.info("DataInitializer: {} registros de ejemplo creados", ejemplos.size());
    }
}
