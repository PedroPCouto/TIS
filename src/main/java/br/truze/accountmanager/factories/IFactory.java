package br.pucminas_accmanager.accountmanager.factories;

@FunctionalInterface
public interface IFactory<I, O> {
    O createObject(I input);
}
