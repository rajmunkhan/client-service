package com.cm.clientservice.mapper;

import com.cm.clientservice.dto.ClientRequestDTO;
import com.cm.clientservice.dto.ClientResponseDTO;
import com.cm.clientservice.model.Client;

public class ClientMapper {
  public  static ClientResponseDTO toDTO(Client client){
    ClientResponseDTO clientResponseDTO = new ClientResponseDTO();
    clientResponseDTO.setId(client.getId().toString());
    clientResponseDTO.setEmail(client.getEmail());
    clientResponseDTO.setLocation(client.getLocation());
    clientResponseDTO.setBrandName(client.getBrandName());
    return clientResponseDTO;
  }

  public  static Client toModel(ClientRequestDTO clientRequestDTO){
    Client client = new Client();
    client.setBrandName(clientRequestDTO.getBrandName());
    client.setEmail(clientRequestDTO.getEmail());
    client.setLocation(clientRequestDTO.getLocation());
    return client;
  }
}
