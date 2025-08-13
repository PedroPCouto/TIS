package br.pucminas_accmanager.accountmanager.mappers;

public interface IMapper <I, O>{
    O mapper(I input);
}
