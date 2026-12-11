package br.com.chamados.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public record HistoricoAtendimento(LocalDateTime dataHora, String descricao, String responsavel) {
    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return "[" + dataHora.format(fmt) + "] " + responsavel + ": " + descricao;
    }
}