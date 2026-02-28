package com.project.padroes_projetos.service;

import com.project.padroes_projetos.model.Client;

public interface ClientService {
    void save(Client client);

    void update(Client client, Long id);

    void delete(Long id);

    Client findById(Long id);

    Iterable<Client> findAll();
}
