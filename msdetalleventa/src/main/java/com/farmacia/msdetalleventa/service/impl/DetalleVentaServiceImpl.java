package com.farmacia.msdetalleventa.service.impl;

import com.farmacia.msdetalleventa.dto.request.DetalleVentaRequestDTO;
import com.farmacia.msdetalleventa.dto.response.DetalleVentaResponseDTO;
import com.farmacia.msdetalleventa.exception.ResourceNotFoundException;
import com.farmacia.msdetalleventa.mapper.DetalleVentaMapper;
import com.farmacia.msdetalleventa.model.DetalleVenta;
import com.farmacia.msdetalleventa.repository.DetalleVentaRepository;
import com.farmacia.msdetalleventa.service.interfaces.DetalleVentaService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class DetalleVentaServiceImpl
        implements DetalleVentaService {

    private final DetalleVentaRepository repository;

    private final DetalleVentaMapper mapper;

    @Override
    public DetalleVentaResponseDTO crearDetalle(
            DetalleVentaRequestDTO dto
    ) {

        log.info(
                "Creando detalle de venta para venta {}",
                dto.getVentaId()
        );

        DetalleVenta detalle =
                mapper.toEntity(dto);

        DetalleVenta guardado =
                repository.save(detalle);

        log.info(
                "Detalle de venta creado con id {}",
                guardado.getId()
        );

        return mapper.toDTO(guardado);
    }

    @Override
    public List<DetalleVentaResponseDTO>
    crearMultiples(
            List<DetalleVentaRequestDTO> detallesDTO
    ) {

        log.info(
                "Guardando lote de detalles. Cantidad: {}",
                detallesDTO.size()
        );

        List<DetalleVenta> detalles =
                detallesDTO
                        .stream()
                        .map(mapper::toEntity)
                        .toList();

        List<DetalleVenta> guardados =
                repository.saveAll(detalles);

        log.info(
                "Detalles guardados correctamente"
        );

        return guardados.stream()
                .map(mapper::toDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<DetalleVentaResponseDTO>
    obtenerPorVenta(
            Long ventaId
    ) {

        log.info(
                "Buscando detalles de venta {}",
                ventaId
        );

        return repository.findByVentaId(ventaId)
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<DetalleVentaResponseDTO> obtenerTodos() {

        log.info("Listando todos los detalles de venta");

        return repository.findAll()
                .stream()
                .map(mapper::toDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public DetalleVentaResponseDTO obtenerPorId(
            Long id
    ) {

        log.info("Buscando detalle de venta con id {}", id);

        DetalleVenta detalle = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Detalle de venta no encontrado con id " + id
                ));

        return mapper.toDTO(detalle);
    }

    @Override
    public DetalleVentaResponseDTO actualizarDetalle(
            Long id,
            DetalleVentaRequestDTO dto
    ) {

        log.info("Actualizando detalle de venta con id {}", id);

        DetalleVenta existente = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Detalle de venta no encontrado con id " + id
                ));

        existente.setVentaId(dto.getVentaId());
        existente.setMedicamentoId(dto.getMedicamentoId());
        existente.setCantidad(dto.getCantidad());
        existente.setPrecioUnitario(dto.getPrecioUnitario());

        DetalleVenta actualizado = repository.save(existente);

        log.info("Detalle de venta actualizado con id {}", actualizado.getId());

        return mapper.toDTO(actualizado);
    }

    @Override
    public void eliminarDetalle(
            Long id
    ) {

        log.info("Eliminando detalle de venta con id {}", id);

        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Detalle de venta no encontrado con id " + id
            );
        }

        repository.deleteById(id);

        log.info("Detalle de venta eliminado con id {}", id);
    }
}
