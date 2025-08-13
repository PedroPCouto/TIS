package br.pucminas_accmanager.accountmanager.repositories;

import br.pucminas_accmanager.accountmanager.models.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ClientRepository extends JpaRepository<Client, UUID> {
    Optional<Client> getClientByCompany(String company);
}
