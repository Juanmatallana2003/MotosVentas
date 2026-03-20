package com.products.backend.service;
import com.products.backend.dto.ClienteDTO;
import com.products.backend.exception.ResourceNotFoundException;
import com.products.backend.model.Cliente;
import com.products.backend.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service @Transactional
public class ClienteService {
    @Autowired private ClienteRepository repo;

    public ClienteDTO crear(ClienteDTO dto){
        if(dto.getEmail()!=null && repo.findByEmail(dto.getEmail()).isPresent())
            throw new IllegalArgumentException("Ya existe cliente con email: "+dto.getEmail());
        if(dto.getCedula()!=null && repo.findByCedula(dto.getCedula()).isPresent())
            throw new IllegalArgumentException("Ya existe cliente con cédula: "+dto.getCedula());
        return toDTO(repo.save(toEntity(dto)));
    }
    public List<ClienteDTO> listarTodos(){ return repo.findAll().stream().map(this::toDTO).collect(Collectors.toList()); }
    public ClienteDTO obtenerPorId(Long id){ return toDTO(repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Cliente",id))); }
    public ClienteDTO actualizar(Long id, ClienteDTO dto){
        Cliente c=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Cliente",id));
        c.setNombre(dto.getNombre()); c.setApellido(dto.getApellido()); c.setEmail(dto.getEmail());
        c.setTelefono(dto.getTelefono()); c.setCedula(dto.getCedula()); c.setDireccion(dto.getDireccion());
        return toDTO(repo.save(c));
    }
    public void eliminar(Long id){ if(!repo.existsById(id)) throw new ResourceNotFoundException("Cliente",id); repo.deleteById(id); }
    public long contarTodos(){ return repo.count(); }

    private ClienteDTO toDTO(Cliente c){
        ClienteDTO d=new ClienteDTO();
        d.setId(c.getId()); d.setNombre(c.getNombre()); d.setApellido(c.getApellido());
        d.setEmail(c.getEmail()); d.setTelefono(c.getTelefono()); d.setCedula(c.getCedula()); d.setDireccion(c.getDireccion());
        return d;
    }
    private Cliente toEntity(ClienteDTO d){
        Cliente c=new Cliente();
        c.setNombre(d.getNombre()); c.setApellido(d.getApellido()); c.setEmail(d.getEmail());
        c.setTelefono(d.getTelefono()); c.setCedula(d.getCedula()); c.setDireccion(d.getDireccion());
        return c;
    }
}