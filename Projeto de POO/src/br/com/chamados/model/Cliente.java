package br.com.chamados.model;

import br.com.chamados.exception.DadosInvalidosException;
import br.com.chamados.util.Validador;

public class Cliente extends Pessoa {
    private String empresa;

    public Cliente(String nome, String cpf, String email, String empresa) throws DadosInvalidosException {
        super(nome, cpf, email);
        setEmpresa(empresa);
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) throws DadosInvalidosException {
        Validador.validarString(empresa, "Empresa");
        this.empresa = empresa.trim();
    }

    @Override
    public String exibirResumo() {
        return String.format("[CLIENTE] %s | CPF: %s | E-mail: %s | Empresa: %s", getNome(), getCpf(), getEmail(), empresa);
    }
}