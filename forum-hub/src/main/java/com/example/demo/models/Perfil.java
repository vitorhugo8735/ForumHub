package com.example.demo.models;

public enum Perfil {
    USUARIO("USUARIO"),
    ADMIN("ADMIN"),
    MODERADOR("MODERADOR");

    private String valor;

    Perfil(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}
