package com.cantina.exceptions;

public class ProdutoIndisponivelException extends RuntimeException {
    public ProdutoIndisponivelException(String nome) {
        super("O produto '" + nome + "' não está disponível no momento");
    }
}