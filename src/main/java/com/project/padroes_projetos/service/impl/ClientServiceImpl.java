package com.project.padroes_projetos.service.impl;

import com.project.padroes_projetos.model.Address;
import com.project.padroes_projetos.model.Client;
import com.project.padroes_projetos.repository.AddressRepository;
import com.project.padroes_projetos.repository.ClientRepository;
import com.project.padroes_projetos.service.ClientService;
import com.project.padroes_projetos.service.ViaCepService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ClientServiceImpl implements ClientService {
    @Autowired
    private ClientRepository clientRepository;
    @Autowired
    private AddressRepository addressRepository;
    @Autowired
    private ViaCepService viaCepService;

    private void saveClientWithCep(Client client) {
        String cep = client.getAddress().getCep();
        Address address = addressRepository.findById(cep).orElseGet(() -> {
            Address newAddress = viaCepService.consultCep(cep);
            addressRepository.save(newAddress);
            return null;
        });

        client.setAddress(address);
        clientRepository.save(client);
    }

    @Override
    public void save(Client client) {
        saveClientWithCep(client);
    }

    @Override
    public void update(Client client, Long id) {
        Optional<Client> optionalClient = clientRepository.findById(id);

        if (optionalClient.isPresent()) {
            delete(id);
            saveClientWithCep(client);
        }
    }

    @Override
    public void delete(Long id) {
        clientRepository.deleteById(id);
    }

    @Override
    public Client findById(Long id) {
        Optional<Client> client = clientRepository.findById(id);
        return client.get();
    }

    @Override
    public Iterable<Client> findAll() {
        return clientRepository.findAll();
    }
}
