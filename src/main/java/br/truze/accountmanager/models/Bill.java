package br.pucminas_accmanager.accountmanager.models;

import br.pucminas_accmanager.accountmanager.models.dtos.BillCreateDTO;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tb_bill")
@NoArgsConstructor
public class Bill {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Getter
    private UUID id;

    private String type_bill; //boleto, nota de débito, fatura, nota fiscal, guias de imposto

    private String status; //novo, pago, não pago, cancelado ...

    private String title;

    private String description;

    private Boolean is_unique;

    private int value_full;

    private int value_cents;

    @JsonIgnore
    @ManyToOne(targetEntity = Client.class)
    @JoinColumn(name = "supplier_id")
    private Client supplier;

    private LocalDateTime due_date;

    private LocalDateTime emission_date;

    @OneToOne(targetEntity = BasicInfo.class)
    @JoinColumn(name = "info_id")
    private BasicInfo info;

    public Bill(BillCreateDTO dto) {
        this.type_bill = dto.type_bill();
        this.status = dto.status();
        this.title = dto.title();
        this.description = dto.description();
        this.is_unique = dto.is_unique();
        this.value_full = dto.value_full();
        this.value_cents = dto.value_cents();
        this.due_date = dto.due_date();
        this.emission_date = dto.emission_date();
    }

    public Bill fillBasicInfo(BasicInfo basic_info){
        this.info = basic_info;
        return this;
    }
}
