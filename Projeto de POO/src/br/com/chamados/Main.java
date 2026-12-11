package br.com.chamados;

import br.com.chamados.exception.DadosInvalidosException;
import br.com.chamados.exception.EntidadeNaoEncontradaException;
import br.com.chamados.exception.OperacaoChamadoException;
import br.com.chamados.model.*;
import br.com.chamados.service.SistemaChamadosService;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static final SistemaChamadosService service = new SistemaChamadosService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        carregarDadosIniciais();
        int opcao = -1;

        while (opcao != 0) {
            exibirMenuPrincipal();
            try {
                opcao = Integer.parseInt(scanner.nextLine());
                switch (opcao) {
                    case 1 -> menuClientes();
                    case 2 -> menuTecnicos();
                    case 3 -> menuChamados();
                    case 4 -> menuRelatorios();
                    case 0 -> System.out.println("Encerrando o sistema...");
                    default -> System.out.println("Opção inválida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erro: Digite um número válido.");
            }
        }
    }

    private static void exibirMenuPrincipal() {
        System.out.println("\n=== SISTEMA DE CONTROLE DE CHAMADOS TÉCNICOS ===");
        System.out.println("1. Gerenciar Clientes");
        System.out.println("2. Gerenciar Técnicos");
        System.out.println("3. Gerenciar Chamados");
        System.out.println("4. Relatórios de Atendimento");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void menuClientes() {
        System.out.println("\n--- CLIENTES ---");
        System.out.println("1. Cadastrar | 2. Listar | 3. Editar | 4. Remover");
        System.out.print("Opção: ");
        try {
            int op = Integer.parseInt(scanner.nextLine());
            switch (op) {
                case 1 -> {
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("CPF (11 dígitos): ");
                    String cpf = scanner.nextLine();
                    System.out.print("E-mail: ");
                    String email = scanner.nextLine();
                    System.out.print("Empresa: ");
                    String empresa = scanner.nextLine();
                    service.cadastrarCliente(new Cliente(nome, cpf, email, empresa));
                    System.out.println("Cliente cadastrado com sucesso!");
                }
                case 2 -> {
                    if (service.listarClientes().isEmpty()) System.out.println("Nenhum cliente cadastrado.");
                    for (Pessoa p : service.listarClientes()) {
                        System.out.println(p.exibirResumo()); // Polimorfismo
                    }
                }
                case 3 -> {
                    System.out.print("CPF do cliente: ");
                    String cpf = scanner.nextLine();
                    System.out.print("Novo e-mail: ");
                    String email = scanner.nextLine();
                    System.out.print("Nova empresa: ");
                    String empresa = scanner.nextLine();
                    service.editarCliente(cpf, email, empresa);
                    System.out.println("Cliente atualizado!");
                }
                case 4 -> {
                    System.out.print("CPF do cliente a remover: ");
                    service.removerCliente(scanner.nextLine());
                    System.out.println("Cliente removido!");
                }
                default -> System.out.println("Opção inválida.");
            }
        } catch (DadosInvalidosException | EntidadeNaoEncontradaException | OperacaoChamadoException e) {
            System.out.println("Aviso: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Erro: Entrada numérica esperada.");
        }
    }

    private static void menuTecnicos() {
        System.out.println("\n--- TÉCNICOS ---");
        System.out.println("1. Cadastrar | 2. Listar | 3. Editar | 4. Remover");
        System.out.print("Opção: ");
        try {
            int op = Integer.parseInt(scanner.nextLine());
            switch (op) {
                case 1 -> {
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("CPF (11 dígitos): ");
                    String cpf = scanner.nextLine();
                    System.out.print("E-mail: ");
                    String email = scanner.nextLine();
                    System.out.print("Especialidade (ex: Redes, Hardware, Software): ");
                    String esp = scanner.nextLine();
                    service.cadastrarTecnico(new Tecnico(nome, cpf, email, esp));
                    System.out.println("Técnico cadastrado com sucesso!");
                }
                case 2 -> {
                    if (service.listarTecnicos().isEmpty()) System.out.println("Nenhum técnico cadastrado.");
                    for (Pessoa p : service.listarTecnicos()) {
                        System.out.println(p.exibirResumo()); // Polimorfismo
                    }
                }
                case 3 -> {
                    System.out.print("CPF do técnico: ");
                    String cpf = scanner.nextLine();
                    System.out.print("Novo e-mail: ");
                    String email = scanner.nextLine();
                    System.out.print("Nova especialidade: ");
                    String esp = scanner.nextLine();
                    service.editarTecnico(cpf, email, esp);
                    System.out.println("Técnico atualizado!");
                }
                case 4 -> {
                    System.out.print("CPF do técnico a remover: ");
                    service.removerTecnico(scanner.nextLine());
                    System.out.println("Técnico removido!");
                }
                default -> System.out.println("Opção inválida.");
            }
        } catch (DadosInvalidosException | EntidadeNaoEncontradaException | OperacaoChamadoException e) {
            System.out.println("Aviso: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Erro: Entrada numérica esperada.");
        }
    }

    private static void menuChamados() {
        System.out.println("\n--- CHAMADOS ---");
        System.out.println("1. Abrir Chamado | 2. Listar Todos | 3. Atribuir Técnico | 4. Escalar Prioridade");
        System.out.println("5. Concluir Chamado | 6. Cancelar Chamado | 7. Ver Histórico | 8. Editar | 9. Excluir");
        System.out.print("Opção: ");
        try {
            int op = Integer.parseInt(scanner.nextLine());
            switch (op) {
                case 1 -> {
                    System.out.print("CPF do Cliente: ");
                    String cpf = scanner.nextLine();
                    System.out.print("Título do problema: ");
                    String titulo = scanner.nextLine();
                    System.out.print("Descrição detalhada: ");
                    String desc = scanner.nextLine();
                    System.out.print("Prioridade (BAIXA, MEDIA, ALTA, URGENTE): ");
                    Prioridade prio = Prioridade.valueOf(scanner.nextLine().trim().toUpperCase());
                    Chamado c = service.abrirChamado(cpf, titulo, desc, prio);
                    System.out.println("Chamado aberto! ID: #" + c.getId());
                }
                case 2 -> {
                    List<Chamado> lista = service.listarTodosChamados();
                    if (lista.isEmpty()) System.out.println("Nenhum chamado registrado.");
                    else lista.forEach(System.out::println);
                }
                case 3 -> {
                    System.out.print("ID do Chamado: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    System.out.print("CPF do Técnico: ");
                    String cpf = scanner.nextLine();
                    service.buscarChamado(id).atribuirTecnico(service.buscarTecnico(cpf));
                    System.out.println("Técnico atribuído e chamado em andamento!");
                }
                case 4 -> {
                    System.out.print("ID do Chamado: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    Chamado c = service.buscarChamado(id);
                    c.priorizar();
                    System.out.println("Nova prioridade: " + c.getPrioridade());
                }
                case 5 -> {
                    System.out.print("ID do Chamado: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    System.out.print("Descrição da solução aplicada: ");
                    String solucao = scanner.nextLine();
                    service.buscarChamado(id).concluir(solucao);
                    System.out.println("Chamado concluído!");
                }
                case 6 -> {
                    System.out.print("ID do Chamado: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    System.out.print("Motivo do cancelamento: ");
                    String motivo = scanner.nextLine();
                    service.buscarChamado(id).cancelar(motivo);
                    System.out.println("Chamado cancelado!");
                }
                case 7 -> {
                    System.out.print("ID do Chamado: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    Chamado c = service.buscarChamado(id);
                    System.out.println("Histórico do Chamado #" + c.getId() + ":");
                    c.getHistorico().forEach(System.out::println);
                }
                case 8 -> {
                    System.out.print("ID do Chamado: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    System.out.print("Novo título: ");
                    String titulo = scanner.nextLine();
                    System.out.print("Nova descrição: ");
                    String desc = scanner.nextLine();
                    service.editarChamado(id, titulo, desc);
                    System.out.println("Chamado atualizado!");
                }
                case 9 -> {
                    System.out.print("ID do Chamado: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    service.excluirChamado(id);
                    System.out.println("Chamado excluído!");
                }
                default -> System.out.println("Opção inválida.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: Valor de prioridade ou número inválido.");
        } catch (DadosInvalidosException | EntidadeNaoEncontradaException | OperacaoChamadoException e) {
            System.out.println("Aviso: " + e.getMessage());
        }
    }

    private static void menuRelatorios() {
        System.out.println("\n--- RELATÓRIOS DE ATENDIMENTO ---");
        System.out.println("1. Filtrar por Status");
        System.out.println("2. Filtrar por Prioridade");
        System.out.println("3. Produtividade (Chamados Concluídos por Técnico)");
        System.out.print("Opção: ");
        try {
            int op = Integer.parseInt(scanner.nextLine());
            switch (op) {
                case 1 -> {
                    System.out.print("Status (ABERTO, EM_ANDAMENTO, CONCLUIDO, CANCELADO): ");
                    StatusChamado st = StatusChamado.valueOf(scanner.nextLine().trim().toUpperCase());
                    List<Chamado> res = service.relatorioPorStatus(st);
                    if (res.isEmpty()) System.out.println("Nenhum chamado com este status.");
                    else res.forEach(System.out::println);
                }
                case 2 -> {
                    System.out.print("Prioridade (BAIXA, MEDIA, ALTA, URGENTE): ");
                    Prioridade pr = Prioridade.valueOf(scanner.nextLine().trim().toUpperCase());
                    List<Chamado> res = service.relatorioPorPrioridade(pr);
                    if (res.isEmpty()) System.out.println("Nenhum chamado com esta prioridade.");
                    else res.forEach(System.out::println);
                }
                case 3 -> {
                    Map<String, Long> prod = service.relatorioAtendimentosConcluidosPorTecnico();
                    if (prod.isEmpty()) System.out.println("Nenhum chamado concluído até o momento.");
                    else prod.forEach((tec, qtd) -> System.out.println("Técnico: " + tec + " | Concluídos: " + qtd));
                }
                default -> System.out.println("Opção inválida.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: Parâmetro inválido.");
        }
    }

    private static void carregarDadosIniciais() {
        try {
            service.cadastrarCliente(new Cliente("Ana Silva", "11122233344", "ana@empresa.com", "TechCorp"));
            service.cadastrarCliente(new Cliente("Carlos Souza", "55566677788", "carlos@loja.com", "Comércio Central"));
            service.cadastrarTecnico(new Tecnico("Marcos Oliveira", "99988877766", "marcos@suporte.com", "Redes e Infraestrutura"));
            service.cadastrarTecnico(new Tecnico("Juliana Costa", "44433322211", "juliana@suporte.com", "Sistemas ERP"));
            service.abrirChamado("11122233344", "Sem acesso à VPN", "Erro de autenticação ao conectar na rede externa.", Prioridade.ALTA);
        } catch (Exception ignored) {
        }
    }
}