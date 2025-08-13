package br.pucminas_accmanager.accountmanager.models;

import br.pucminas_accmanager.accountmanager.models.dtos.ClientCreateDTO;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "tb_client")
@NoArgsConstructor
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Getter
    private UUID id;

    private String company;

    private String identifier;

    //s/obrigatoriedade
    private String address;

    @OneToOne(targetEntity = BasicInfo.class)
    @JoinColumn(name = "info_id")
    private BasicInfo info;

    public Client(ClientCreateDTO dto) {
        this.company = dto.company();
        this.identifier = dto.identifier();
        this.address = dto.address();
    }

    public Client fillBasicInfo(BasicInfo basic_info){
        this.info = basic_info;
        return this;
    }

}
