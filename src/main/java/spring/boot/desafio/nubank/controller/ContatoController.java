package spring.boot.desafio.nubank.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import spring.boot.desafio.nubank.dto.ContatosDTO;
import spring.boot.desafio.nubank.model.Clientes;
import spring.boot.desafio.nubank.model.Contatos;
import spring.boot.desafio.nubank.repositoy.ClientesRepository;
import spring.boot.desafio.nubank.repositoy.ContatosRepository;

import java.util.Optional;

@RestController
@RequestMapping("/contatos")
public class ContatoController {

    @Autowired
    private ContatosRepository contatosRepository;

    @Autowired
    private ClientesRepository clientesRepository;

    @PostMapping
    public ResponseEntity<?> criar(@RequestBody ContatosDTO dto) {

        Optional<Clientes> clientesOpt = clientesRepository.findById(dto.getClientesId());
        if(clientesOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Cliente não encontrado");
        }

        Contatos contatos = new Contatos();
        contatos.setTelefone(dto.getTelefone());
        contatos.setEmail(dto.getEmail());
        contatos.setClientes(clientesOpt.get());
        contatosRepository.save(contatos);

        return ResponseEntity.status(HttpStatus.CREATED).body(contatos);
    }


}
