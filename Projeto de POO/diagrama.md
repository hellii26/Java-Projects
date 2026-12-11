# Diagrama de Classes - Sistema de Controle de Chamados Técnicos

```mermaid
classDiagram
    class Pessoa {
        <<abstract>>
        -String nome
        -String cpf
        -String email
        +Pessoa(String nome, String cpf, String email)
        +getNome() String
        +getCpf() String
        +getEmail() String
        +setEmail(String email) void
        +exibirResumo()* String
    }

    class Cliente {
        -String empresa
        +Cliente(String nome, String cpf, String email, String empresa)
        +getEmpresa() String
        +setEmpresa(String empresa) void
        +exibirResumo() String
    }

    class Tecnico {
        -String especialidade
        -boolean disponivel
        +Tecnico(String nome, String cpf, String email, String especialidade)
        +getEspecialidade() String
        +isDisponivel() boolean
        +setDisponivel(boolean disponivel) void
        +exibirResumo() String
    }

    class Priorizavel {
        <<interface>>
        +priorizar() void
    }

    class Prioridade {
        <<enumeration>>
        BAIXA
        MEDIA
        ALTA
        URGENTE
    }

    class StatusChamado {
        <<enumeration>>
        ABERTO
        EM_ANDAMENTO
        CONCLUIDO
        CANCELADO
    }

    class HistoricoAtendimento {
        <<record>>
        +LocalDateTime dataHora
        +String descricao
        +String responsavel
    }

    class Chamado {
        -int id
        -String titulo
        -String descricao
        -Cliente cliente
        -Tecnico tecnico
        -Prioridade prioridade
        -StatusChamado status
        -LocalDateTime dataAbertura
        -List~HistoricoAtendimento~ historico
        +Chamado(int id, String titulo, String descricao, Cliente cliente, Prioridade prioridade)
        +atribuirTecnico(Tecnico tecnico) void
        +concluir(String solucao) void
        +cancelar(String motivo) void
        +priorizar() void
        +adicionarHistorico(String descricao, String responsavel) void
    }

    Pessoa <|-- Cliente
    Pessoa <|-- Tecnico
    Priorizavel <|.. Chamado
    Chamado --> Cliente
    Chamado --> Tecnico
    Chamado --> Prioridade
    Chamado --> StatusChamado
    Chamado *-- HistoricoAtendimento
```