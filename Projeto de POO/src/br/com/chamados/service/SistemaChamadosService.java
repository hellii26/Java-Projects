package br.com.chamados.service;

import br.com.chamados.exception.DadosInvalidosException;
import br.com.chamados.exception.EntidadeNaoEncontradaException;
import br.com.chamados.exception.OperacaoChamadoException;
import br.com.chamados.model.*;

import java.util.*;
import java.util.stream.Collectors;

public class SistemaChamadosService {
    private Map<String, Cliente> clientes = new HashMap<>();
    private Map<String, Tecnico> tecnicos = new HashMap<>();
    private List<Chamado> chamados = new ArrayList<>();
    private int proximoIdChamado = 1;

    // --- CRUD CLIENTES ---
    public void cadastrarCliente(Cliente cliente) throws DadosInvalidosException {
        if (clientes.containsKey(cliente.getCpf()) || tecnicos.containsKey(cliente.getCpf())) {
            throw new DadosInvalidosException("Já existe um cadastro com o CPF informado.");
        }
        clientes.put(cliente.getCpf(), cliente);
    }

    public Cliente buscarCliente(String cpf) throws EntidadeNaoEncontradaException {
        Cliente c = clientes.get(cpf.replaceAll("[^0-9]", ""));
        if (c == null) throw new EntidadeNaoEncontradaException("Cliente não encontrado com o CPF: " + cpf);
        return c;
    }

    public void editarCliente(String cpf, String novoEmail, String novaEmpresa)
            throws EntidadeNaoEncontradaException, DadosInvalidosException {
        Cliente c = buscarCliente(cpf);
        c.setEmail(novoEmail);
        c.setEmpresa(novaEmpresa);
    }

    public void removerCliente(String cpf) throws EntidadeNaoEncontradaException, OperacaoChamadoException {
        Cliente c = buscarCliente(cpf);
        boolean possuiChamadoAtivo = chamados.stream()
                .anyMatch(ch -> ch.getCliente().equals(c) &&
                        (ch.getStatus() == StatusChamado.ABERTO || ch.getStatus() == StatusChamado.EM_ANDAMENTO));
        if (possuiChamadoAtivo) {
            throw new OperacaoChamadoException("Não é possível remover cliente com chamados ativos.");
        }
        clientes.remove(c.getCpf());
    }

    public Collection<Cliente> listarClientes() {
        return clientes.values();
    }

    // --- CRUD TÉCNICOS ---
    public void cadastrarTecnico(Tecnico tecnico) throws DadosInvalidosException {
        if (tecnicos.containsKey(tecnico.getCpf()) || clientes.containsKey(tecnico.getCpf())) {
            throw new DadosInvalidosException("Já existe um cadastro com o CPF informado.");
        }
        tecnicos.put(tecnico.getCpf(), tecnico);
    }

    public Tecnico buscarTecnico(String cpf) throws EntidadeNaoEncontradaException {
        Tecnico t = tecnicos.get(cpf.replaceAll("[^0-9]", ""));
        if (t == null) throw new EntidadeNaoEncontradaException("Técnico não encontrado com o CPF: " + cpf);
        return t;
    }

    public void editarTecnico(String cpf, String novoEmail, String novaEspecialidade)
            throws EntidadeNaoEncontradaException, DadosInvalidosException {
        Tecnico t = buscarTecnico(cpf);
        t.setEmail(novoEmail);
        t.setEspecialidade(novaEspecialidade);
    }

    public void removerTecnico(String cpf) throws EntidadeNaoEncontradaException, OperacaoChamadoException {
        Tecnico t = buscarTecnico(cpf);
        if (!t.isDisponivel()) {
            throw new OperacaoChamadoException("Não é possível remover um técnico que está em atendimento.");
        }
        tecnicos.remove(t.getCpf());
    }

    public Collection<Tecnico> listarTecnicos() {
        return tecnicos.values();
    }

    // --- GESTÃO DE CHAMADOS ---
    public Chamado abrirChamado(String cpfCliente, String titulo, String descricao, Prioridade prioridade)
            throws EntidadeNaoEncontradaException, DadosInvalidosException {
        Cliente cliente = buscarCliente(cpfCliente);
        Chamado chamado = new Chamado(proximoIdChamado++, titulo, descricao, cliente, prioridade);
        chamados.add(chamado);
        return chamado;
    }

    public Chamado buscarChamado(int id) throws EntidadeNaoEncontradaException {
        return chamados.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Chamado #" + id + " não encontrado."));
    }

    public void editarChamado(int id, String novoTitulo, String novaDescricao)
            throws EntidadeNaoEncontradaException, DadosInvalidosException, OperacaoChamadoException {
        Chamado c = buscarChamado(id);
        if (c.getStatus() == StatusChamado.CONCLUIDO || c.getStatus() == StatusChamado.CANCELADO) {
            throw new OperacaoChamadoException("Não é possível editar um chamado encerrado.");
        }
        c.setTitulo(novoTitulo);
        c.setDescricao(novaDescricao);
        c.adicionarHistorico("Título/descrição atualizados.", "Sistema");
    }

    public void excluirChamado(int id) throws EntidadeNaoEncontradaException, OperacaoChamadoException {
        Chamado c = buscarChamado(id);
        if (c.getStatus() == StatusChamado.EM_ANDAMENTO) {
            throw new OperacaoChamadoException("Encerre ou cancele o chamado antes de excluí-lo.");
        }
        chamados.remove(c);
    }

    public List<Chamado> listarTodosChamados() {
        return Collections.unmodifiableList(chamados);
    }

    // --- RELATÓRIOS ---
    public List<Chamado> relatorioPorStatus(StatusChamado status) {
        return chamados.stream()
                .filter(c -> c.getStatus() == status)
                .collect(Collectors.toList());
    }

    public List<Chamado> relatorioPorPrioridade(Prioridade prioridade) {
        return chamados.stream()
                .filter(c -> c.getPrioridade() == prioridade)
                .collect(Collectors.toList());
    }

    public Map<String, Long> relatorioAtendimentosConcluidosPorTecnico() {
        return chamados.stream()
                .filter(c -> c.getStatus() == StatusChamado.CONCLUIDO && c.getTecnico() != null)
                .collect(Collectors.groupingBy(c -> c.getTecnico().getNome(), Collectors.counting()));
    }
}