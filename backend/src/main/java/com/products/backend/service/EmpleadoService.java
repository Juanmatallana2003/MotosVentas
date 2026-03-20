package com.products.backend.service;
import com.products.backend.dto.EmpleadoDTO;
import com.products.backend.exception.ResourceNotFoundException;
import com.products.backend.model.Empleado;
import com.products.backend.repository.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service @Transactional
public class EmpleadoService {
    @Autowired private EmpleadoRepository repo;

    public EmpleadoDTO crear(EmpleadoDTO dto){ return toDTO(repo.save(toEntity(dto))); }
    public List<EmpleadoDTO> listarTodos(){ return repo.findAll().stream().map(this::toDTO).collect(Collectors.toList()); }
    public List<EmpleadoDTO> listarActivos(){ return repo.findByActivoTrue().stream().map(this::toDTO).collect(Collectors.toList()); }
    public EmpleadoDTO obtenerPorId(Long id){ return toDTO(repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Empleado",id))); }
    public EmpleadoDTO actualizar(Long id, EmpleadoDTO dto){
        Empleado e=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Empleado",id));
        e.setNombre(dto.getNombre()); e.setApellido(dto.getApellido()); e.setCargo(dto.getCargo());
        e.setEmail(dto.getEmail()); e.setTelefono(dto.getTelefono()); e.setActivo(dto.isActivo());
        return toDTO(repo.save(e));
    }
    public void eliminar(Long id){ if(!repo.existsById(id)) throw new ResourceNotFoundException("Empleado",id); repo.deleteById(id); }
    public long contarActivos(){ return repo.countByActivoTrue(); }

    private EmpleadoDTO toDTO(Empleado e){
        EmpleadoDTO d=new EmpleadoDTO();
        d.setId(e.getId()); d.setNombre(e.getNombre()); d.setApellido(e.getApellido());
        d.setCargo(e.getCargo()); d.setEmail(e.getEmail()); d.setTelefono(e.getTelefono()); d.setActivo(e.isActivo());
        return d;
    }
    private Empleado toEntity(EmpleadoDTO d){
        Empleado e=new Empleado();
        e.setNombre(d.getNombre()); e.setApellido(d.getApellido()); e.setCargo(d.getCargo());
        e.setEmail(d.getEmail()); e.setTelefono(d.getTelefono()); e.setActivo(d.isActivo());
        return e;
    }
}