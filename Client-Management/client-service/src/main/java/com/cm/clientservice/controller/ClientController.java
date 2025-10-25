package com.cm.clientservice.controller;

import com.cm.clientservice.dto.ClientRequestDTO;
import com.cm.clientservice.dto.ClientResponseDTO;
import com.cm.clientservice.service.ClientService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clients") // https://localhost:4000/clients
public class ClientController {

  private  final ClientService clientService;

  public ClientController(ClientService clientService) {
    this.clientService = clientService;
  }

  @GetMapping
  public ResponseEntity<List<ClientResponseDTO>> getClient(){
    List<ClientResponseDTO> clients = clientService.getClients();
    return ResponseEntity.ok().body(clients);
  }

  @PostMapping
  public ResponseEntity<ClientResponseDTO> createClient(@Valid @RequestBody ClientRequestDTO clientRequestDTO){
    return ResponseEntity.ok().body(clientService.createClients(clientRequestDTO));
  }
}
