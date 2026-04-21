package com.aprendizado.contadordio;

// Classe que representa a exceção de negócio
public class ParametrosInvalidosException extends Exception {
    public ParametrosInvalidosException(String mensagem) {
        super(mensagem);
    }
}