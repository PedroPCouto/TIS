package br.pucminas_accmanager.accountmanager.models;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tb_basic_info")
public class BasicInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(targetEntity = User.class)
    @JoinColumn(name = "created_user_id")
    @Nullable
    private User created_user;

    @ManyToOne(targetEntity = User.class)
    @JoinColumn(name = "last_modified_user_id")
    @Nullable
    private User last_modified_user;

    private LocalDateTime created_date;

    private LocalDateTime last_modified_date;

    public BasicInfo(){
        fillDates();
    }

    private void fillDates(){

        LocalDateTime now = LocalDateTime.now();

        this.created_date = now;
        this.last_modified_date = now;
    }

    public void fillUsers(User user){
        this.created_user = user;
        this.last_modified_user = user;
    }
}

