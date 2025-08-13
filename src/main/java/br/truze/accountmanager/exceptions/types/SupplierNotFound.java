package br.pucminas_accmanager.accountmanager.exceptions.types;

public class SupplierNotFound extends RuntimeException {

    public SupplierNotFound(String supplier) {
        super("Fornecedor não encontrado: " + supplier);
    }
}
