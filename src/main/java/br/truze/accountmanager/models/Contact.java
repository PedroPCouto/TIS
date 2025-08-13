package br.pucminas_accmanager.accountmanager.models;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "tb_contact")
public class Contact {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String name;

    private String number;

    private String email;

    private String type; //enum

    @OneToOne(targetEntity = BasicInfo.class)
    @JoinColumn(name = "info_id")
    private BasicInfo info;
}
