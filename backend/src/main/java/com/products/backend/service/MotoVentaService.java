package com.products.backend.service;
import com.products.backend.dto.MotoVentaDTO;
import com.products.backend.exception.ResourceNotFoundException;
import com.products.backend.model.MotoVenta;
import com.products.backend.model.enums.EstadoMotoVenta;
import com.products.backend.repository.MotoVentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service @Transactional
public class MotoVentaService {
    @Autowired private MotoVentaRepository repo;

    public MotoVentaDTO crear(MotoVentaDTO dto){ return toDTO(repo.save(toEntity(dto))); }
    public List<MotoVentaDTO> listarTodas(){ return repo.findAll().stream().map(this::toDTO).collect(Collectors.toList()); }
    public List<MotoVentaDTO> disponibles(){ return repo.findByEstado(EstadoMotoVenta.DISPONIBLE).stream().map(this::toDTO).collect(Collectors.toList()); }
    public MotoVentaDTO obtenerPorId(Long id){ return toDTO(repo.findById(id).orElseThrow(()->new ResourceNotFoundException("MotoVenta",id))); }
    public MotoVentaDTO actualizar(Long id, MotoVentaDTO dto){
        MotoVenta m=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("MotoVenta",id));
        m.setMarca(dto.getMarca()); m.setModelo(dto.getModelo()); m.setAnio(dto.getAnio());
        m.setColor(dto.getColor()); m.setCilindraje(dto.getCilindraje()); m.setKilometraje(dto.getKilometraje());
        m.setPrecio(dto.getPrecio()); if(dto.getEstado()!=null) m.setEstado(dto.getEstado());
        m.setDescripcion(dto.getDescripcion()); m.setImagenUrl(dto.getImagenUrl());
        return toDTO(repo.save(m));
    }
    public void marcarVendida(Long id){
        MotoVenta m=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("MotoVenta",id));
        if(m.getEstado()==EstadoMotoVenta.VENDIDA) throw new IllegalArgumentException("La moto ya fue vendida");
        m.setEstado(EstadoMotoVenta.VENDIDA); repo.save(m);
    }
    public void eliminar(Long id){ if(!repo.existsById(id)) throw new ResourceNotFoundException("MotoVenta",id); repo.deleteById(id); }
    public long contarDisponibles(){ return repo.countByEstado(EstadoMotoVenta.DISPONIBLE); }
    public long contarTotal(){ return repo.count(); }

    private MotoVentaDTO toDTO(MotoVenta m){
        MotoVentaDTO d=new MotoVentaDTO();
        d.setId(m.getId()); d.setMarca(m.getMarca()); d.setModelo(m.getModelo()); d.setAnio(m.getAnio());
        d.setColor(m.getColor()); d.setCilindraje(m.getCilindraje()); d.setKilometraje(m.getKilometraje());
        d.setPrecio(m.getPrecio()); d.setEstado(m.getEstado()); d.setDescripcion(m.getDescripcion()); d.setImagenUrl(m.getImagenUrl());
        return d;
    }
    private MotoVenta toEntity(MotoVentaDTO d){
        MotoVenta m=new MotoVenta();
        m.setMarca(d.getMarca()); m.setModelo(d.getModelo()); m.setAnio(d.getAnio());
        m.setColor(d.getColor()); m.setCilindraje(d.getCilindraje()); m.setKilometraje(d.getKilometraje());
        m.setPrecio(d.getPrecio()); if(d.getEstado()!=null) m.setEstado(d.getEstado());
        m.setDescripcion(d.getDescripcion()); m.setImagenUrl(d.getImagenUrl());
        return m;
    }
}