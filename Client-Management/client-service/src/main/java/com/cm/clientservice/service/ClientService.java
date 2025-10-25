package com.cm.clientservice.service;

import com.cm.clientservice.dto.ClientRequestDTO;
import com.cm.clientservice.dto.ClientResponseDTO;
import com.cm.clientservice.mapper.ClientMapper;
import com.cm.clientservice.model.Client;
import com.cm.clientservice.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientService {
  private ClientRepository clientRepository;

  public ClientService(ClientRepository clientRepository){
    this.clientRepository=clientRepository;
  }

  public List<ClientResponseDTO> getClients(){
    List<Client> clients = clientRepository.findAll();
    return clients.stream().map(ClientMapper::toDTO).toList();
  }

  public ClientResponseDTO createClients(ClientRequestDTO clientRequestDTO){
    Client newClient = clientRepository.save(ClientMapper.toModel(clientRequestDTO));
    return ClientMapper.toDTO(newClient);
  }
}
