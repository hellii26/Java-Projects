package br.com.chamados.model;

import br.com.chamados.exception.OperacaoChamadoException;

public interface Priorizavel {
    void priorizar() throws OperacaoChamadoException;
}