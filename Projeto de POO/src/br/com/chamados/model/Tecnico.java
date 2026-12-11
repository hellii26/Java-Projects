package br.com.chamados.model;

import br.com.chamados.exception.DadosInvalidosException;
import br.com.chamados.util.Validador;

public class Tecnico extends Pessoa {
    private String especialidade;
    private boolean disponivel;

    public Tecnico(String nome, String cpf, String email, String especialidade) throws DadosInvalidosException {
        super(nome, cpf, email);
        setEspecialidade(especialidade);
        this.disponivel = true;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) throws DadosInvalidosException {
        Validador.validarString(especialidade, "Especialidade");
        this.especialidade = especialidade.trim();
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    @Override
    public String exibirResumo() {
        String status = disponivel ? "Disponível" : "Ocupado";
        return String.format("[TÉCNICO] %s | CPF: %s | Especialidade: %s | Status: %s", getNome(), getCpf(), especialidade, status);
    }
}