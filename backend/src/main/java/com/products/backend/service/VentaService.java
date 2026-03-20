package com.products.backend.service;
import com.products.backend.dto.VentaDTO;
import com.products.backend.exception.ResourceNotFoundException;
import com.products.backend.model.*;
import com.products.backend.model.enums.EstadoMotoVenta;
import com.products.backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service @Transactional
public class VentaService {
    @Autowired private VentaRepository ventaRepo;
    @Autowired private ClienteRepository clienteRepo;
    @Autowired private MotoVentaRepository motoRepo;
    @Autowired private EmpleadoRepository empleadoRepo;

    public VentaDTO crear(VentaDTO dto){
        Cliente cliente=clienteRepo.findById(dto.getClienteId()).orElseThrow(()->new ResourceNotFoundException("Cliente",dto.getClienteId()));
        MotoVenta moto=motoRepo.findById(dto.getMotoVentaId()).orElseThrow(()->new ResourceNotFoundException("MotoVenta",dto.getMotoVentaId()));
        if(moto.getEstado()==EstadoMotoVenta.VENDIDA) throw new IllegalArgumentException("La moto no está disponible");
        Venta v=new Venta();
        v.setFecha(dto.getFecha()!=null?dto.getFecha():LocalDate.now());
        v.setPrecioFinal(dto.getPrecioFinal()); v.setMetodoPago(dto.getMetodoPago()); v.setObservaciones(dto.getObservaciones());
        v.setCliente(cliente); v.setMotoVenta(moto);
        if(dto.getEmpleadoId()!=null){
            Empleado e=empleadoRepo.findById(dto.getEmpleadoId()).orElseThrow(()->new ResourceNotFoundException("Empleado",dto.getEmpleadoId()));
            v.setEmpleado(e);
        }
        moto.setEstado(EstadoMotoVenta.VENDIDA); motoRepo.save(moto);
        return toDTO(ventaRepo.save(v));
    }
    public List<VentaDTO> listarTodas(){ return ventaRepo.findAll().stream().map(this::toDTO).collect(Collectors.toList()); }
    public VentaDTO obtenerPorId(Long id){ return toDTO(ventaRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Venta",id))); }
    public void eliminar(Long id){ if(!ventaRepo.existsById(id)) throw new ResourceNotFoundException("Venta",id); ventaRepo.deleteById(id); }

    private VentaDTO toDTO(Venta v){
        VentaDTO d=new VentaDTO();
        d.setId(v.getId()); d.setFecha(v.getFecha()); d.setPrecioFinal(v.getPrecioFinal()); d.setMetodoPago(v.getMetodoPago()); d.setObservaciones(v.getObservaciones());
        if(v.getCliente()!=null){ d.setClienteId(v.getCliente().getId()); d.setClienteNombre(v.getCliente().getNombre()+" "+v.getCliente().getApellido()); }
        if(v.getMotoVenta()!=null){ d.setMotoVentaId(v.getMotoVenta().getId()); d.setMotoVentaInfo(v.getMotoVenta().getMarca()+" "+v.getMotoVenta().getModelo()+" "+v.getMotoVenta().getAnio()); }
        if(v.getEmpleado()!=null){ d.setEmpleadoId(v.getEmpleado().getId()); d.setEmpleadoNombre(v.getEmpleado().getNombre()+" "+v.getEmpleado().getApellido()); }
        return d;
    }
}