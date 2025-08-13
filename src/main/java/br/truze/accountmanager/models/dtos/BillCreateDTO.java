package br.pucminas_accmanager.accountmanager.models.dtos;

import java.time.LocalDateTime;

public record BillCreateDTO(
        String type_bill,
        String status,
        String title,
        String description,
        Boolean is_unique,
        int value_full,
        int value_cents,
        String supplier_name,
        LocalDateTime due_date,
        LocalDateTime emission_date
    ) {
}
