package br.com.chamados.model;

import br.com.chamados.exception.DadosInvalidosException;
import br.com.chamados.util.Validador;

public abstract class Pessoa {
    private String nome;
    private String cpf;
    private String email;

    public Pessoa(String nome, String cpf, String email) throws DadosInvalidosException {
        setNome(nome);
        Validador.validarCPF(cpf);
        this.cpf = cpf.replaceAll("[^0-9]", "");
        setEmail(email);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) throws DadosInvalidosException {
        Validador.validarString(nome, "Nome");
        this.nome = nome.trim();
    }

    public String getCpf() {
        return cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) throws DadosInvalidosException {
        Validador.validarEmail(email);
        this.email = email.trim();
    }

    public abstract String exibirResumo();
}