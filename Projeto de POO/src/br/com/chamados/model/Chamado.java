package br.com.chamados.model;

import br.com.chamados.exception.DadosInvalidosException;
import br.com.chamados.exception.OperacaoChamadoException;
import br.com.chamados.util.Validador;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Chamado implements Priorizavel {
    private int id;
    private String titulo;
    private String descricao;
    private Cliente cliente;
    private Tecnico tecnico;
    private Prioridade prioridade;
    private StatusChamado status;
    private LocalDateTime dataAbertura;
    private List<HistoricoAtendimento> historico;

    public Chamado(int id, String titulo, String descricao, Cliente cliente, Prioridade prioridade) throws DadosInvalidosException {
        Validador.validarString(titulo, "Título");
        Validador.validarString(descricao, "Descrição");
        if (cliente == null) throw new DadosInvalidosException("Cliente obrigatório.");

        this.id = id;
        this.titulo = titulo.trim();
        this.descricao = descricao.trim();
        this.cliente = cliente;
        this.prioridade = (prioridade != null) ? prioridade : Prioridade.MEDIA;
        this.status = StatusChamado.ABERTO;
        this.dataAbertura = LocalDateTime.now();
        this.historico = new ArrayList<>();
        adicionarHistorico("Chamado aberto no sistema.", cliente.getNome());
    }

    public void atribuirTecnico(Tecnico tecnico) throws OperacaoChamadoException {
        if (status == StatusChamado.CONCLUIDO || status == StatusChamado.CANCELADO) {
            throw new OperacaoChamadoException("Não é possível atribuir técnico a um chamado encerrado.");
        }
        if (!tecnico.isDisponivel()) {
            throw new OperacaoChamadoException("O técnico " + tecnico.getNome() + " está indisponível no momento.");
        }
        if (this.tecnico != null) {
            this.tecnico.setDisponivel(true);
        }
        this.tecnico = tecnico;
        this.tecnico.setDisponivel(false);
        this.status = StatusChamado.EM_ANDAMENTO;
        adicionarHistorico("Atribuído ao técnico " + tecnico.getNome(), "Sistema");
    }

    public void concluir(String solucao) throws OperacaoChamadoException, DadosInvalidosException {
        if (status != StatusChamado.EM_ANDAMENTO) {
            throw new OperacaoChamadoException("Apenas chamados EM ANDAMENTO podem ser concluídos.");
        }
        Validador.validarString(solucao, "Solução");
        this.status = StatusChamado.CONCLUIDO;
        if (this.tecnico != null) {
            this.tecnico.setDisponivel(true);
        }
        adicionarHistorico("Chamado concluído. Solução: " + solucao, tecnico != null ? tecnico.getNome() : "Sistema");
    }

    public void cancelar(String motivo) throws OperacaoChamadoException, DadosInvalidosException {
        if (status == StatusChamado.CONCLUIDO || status == StatusChamado.CANCELADO) {
            throw new OperacaoChamadoException("Este chamado já foi encerrado.");
        }
        Validador.validarString(motivo, "Motivo do cancelamento");
        this.status = StatusChamado.CANCELADO;
        if (this.tecnico != null) {
            this.tecnico.setDisponivel(true);
        }
        adicionarHistorico("Chamado cancelado. Motivo: " + motivo, "Sistema");
    }

    @Override
    public void priorizar() throws OperacaoChamadoException {
        if (status == StatusChamado.CONCLUIDO || status == StatusChamado.CANCELADO) {
            throw new OperacaoChamadoException("Não é possível alterar a prioridade de um chamado encerrado.");
        }
        switch (prioridade) {
            case BAIXA -> prioridade = Prioridade.MEDIA;
            case MEDIA -> prioridade = Prioridade.ALTA;
            case ALTA -> prioridade = Prioridade.URGENTE;
            case URGENTE -> throw new OperacaoChamadoException("O chamado já está na prioridade máxima (URGENTE).");
        }
        adicionarHistorico("Prioridade escalada para " + prioridade, "Sistema");
    }

    public void adicionarHistorico(String descricao, String responsavel) {
        historico.add(new HistoricoAtendimento(LocalDateTime.now(), descricao, responsavel));
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) throws DadosInvalidosException {
        Validador.validarString(titulo, "Título");
        this.titulo = titulo.trim();
    }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) throws DadosInvalidosException {
        Validador.validarString(descricao, "Descrição");
        this.descricao = descricao.trim();
    }
    public Cliente getCliente() { return cliente; }
    public Tecnico getTecnico() { return tecnico; }
    public Prioridade getPrioridade() { return prioridade; }
    public StatusChamado getStatus() { return status; }
    public List<HistoricoAtendimento> getHistorico() { return Collections.unmodifiableList(historico); }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        String nomeTecnico = (tecnico != null) ? tecnico.getNome() : "Não atribuído";
        return String.format("ID #%d | %s | Status: %s | Prioridade: %s | Cliente: %s | Técnico: %s | Aberto em: %s",
                id, titulo, status, prioridade, cliente.getNome(), nomeTecnico, dataAbertura.format(fmt));
    }
}