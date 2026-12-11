package br.com.chamados.util;

import br.com.chamados.exception.DadosInvalidosException;

public class Validador {

    public static void validarString(String valor, String nomeCampo) throws DadosInvalidosException {
        if (valor == null || valor.trim().isEmpty()) {
            throw new DadosInvalidosException("O campo " + nomeCampo + " deve ser preenchido.");
        }
    }

    public static void validarCPF(String cpf) throws DadosInvalidosException {
        if (cpf == null || !cpf.replaceAll("[^0-9]", "").matches("\\d{11}")) {
            throw new DadosInvalidosException("CPF inválido. Insira ao menos 11 caracteres numéricos.");
        }
    }

    public static void validarEmail(String email) throws DadosInvalidosException {
        if (email == null || !email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            throw new DadosInvalidosException("Email inválido. Use o formato usuario@dominio.com.");
        }
    }
}