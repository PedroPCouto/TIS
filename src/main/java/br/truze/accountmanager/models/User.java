package br.pucminas_accmanager.accountmanager.models;

import br.pucminas_accmanager.accountmanager.models.dtos.UserCreateDTO;
import br.pucminas_accmanager.accountmanager.singletons.PasswordEncoderSingleton;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "tb_user")
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Getter
    private UUID id;

    private String username;

    @Getter
    private String password;

    @Getter
    private String email;

    private String role;

    @OneToOne(targetEntity = BasicInfo.class)
    @JoinColumn(name = "info_id")
    @Getter
    private BasicInfo info;

    public User(UserCreateDTO dto){
        this.username = dto.username();
        this.password = PasswordEncoderSingleton.getInstance().encode(dto.password());
        this.email = dto.email();
        this.role = dto.role();
    }

    public User fillBasicInfo(BasicInfo basic_info){
        this.info = basic_info;
        return this;
    }

}
