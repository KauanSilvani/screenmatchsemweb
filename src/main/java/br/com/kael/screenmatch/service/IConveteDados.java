package br.com.kael.screenmatch.service;

public interface IConveteDados {
    <T> T obterDados(String json, Class <T> classe);
}
