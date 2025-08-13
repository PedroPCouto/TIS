package br.pucminas_accmanager.accountmanager.repositories;

import br.pucminas_accmanager.accountmanager.models.Bill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface BillRepository extends JpaRepository<Bill, UUID> {
}
