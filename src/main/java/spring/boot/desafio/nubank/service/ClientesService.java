package spring.boot.desafio.nubank.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import spring.boot.desafio.nubank.dto.ClientesDTO;
import spring.boot.desafio.nubank.dto.ClientesResponseDTO;
import spring.boot.desafio.nubank.dto.ContatosResponseDTO;
import spring.boot.desafio.nubank.model.Clientes;
import spring.boot.desafio.nubank.model.Contatos;
import spring.boot.desafio.nubank.repositoy.ClientesRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClientesService {

    @Autowired
    private ClientesRepository clientesRepository;

    public Clientes salvarCliente(ClientesDTO dto) {
        Clientes clientes = new Clientes();
        clientes.setNome(dto.getNome());

        if(dto.getContatos() != null && dto.getContatos().size() > 0) {
            List<Contatos> contatos = dto.getContatos().stream()
                    .map(c -> {
                        Contatos contato = new Contatos();
                        contato.setTelefone(c.getTelefone());
                        contato.setEmail(c.getEmail());
                        contato.setClientes(clientes);
                        return contato;})
                    .collect(Collectors.toList());
            clientes.setContatos(contatos);
        }
        return clientesRepository.save(clientes);
    }

    public List<ClientesResponseDTO> listarTodos() {
        return clientesRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    public List<ContatosResponseDTO> listarContatosPorCliente(Long clienteId) {
        Clientes clientes = clientesRepository.findById(clienteId)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        return clientes.getContatos().stream()
                .map(c -> {
                    ContatosResponseDTO contatosDTO = new ContatosResponseDTO();
                    contatosDTO.setId(c.getId());
                    contatosDTO.setTelefone(c.getTelefone());
                    contatosDTO.setEmail(c.getEmail());
                    return contatosDTO;})
                .collect(Collectors.toList());
    }

    private ClientesResponseDTO toDTO(Clientes clientes) {
        ClientesResponseDTO dto = new ClientesResponseDTO();
        dto.setId(clientes.getId());
        dto.setNome(clientes.getNome());

        List<ContatosResponseDTO> contatos = clientes.getContatos().stream()
                .map(c -> {
                    ContatosResponseDTO contatosDTO = new ContatosResponseDTO();
                    contatosDTO.setId(c.getId());
                    contatosDTO.setTelefone(c.getTelefone());
                    contatosDTO.setEmail(c.getEmail());
                    return contatosDTO;})
                .collect(Collectors.toList());
        dto.setContatos(contatos);

        return dto;
    }

}
