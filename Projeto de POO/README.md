# Sistema de Controle de Chamados Técnicos

Projeto desenvolvido para a disciplina de **Programação Orientada a Objetos (POO)** em Java. O sistema realiza o gerenciamento completo de clientes, técnicos e chamados de suporte via console.

## Funcionalidades Implementadas

- **CRUD Completo:** Cadastro, consulta, edição e exclusão de Clientes, Técnicos e Chamados.
- **Fluxo de Atendimento:** Abertura de chamados, atribuição de técnicos disponíveis, escala de prioridade, conclusão com registro de solução e cancelamento.
- **Relatórios:** Listagem de chamados filtrados por status ou prioridade e contagem de atendimentos concluídos por técnico.
- **Validações e Regras de Negócio:** Verificação de CPF, formato de email, campos obrigatórios e bloqueio de alterações em chamados já encerrados.

## Conceitos de POO Aplicados

- **Herança e Classes Abstratas:** `Cliente` e `Tecnico` estendem a superclasse abstrata `Pessoa`.
- **Polimorfismo:** Sobrescrita do método `exibirResumo()` nas subclasses de `Pessoa`.
- **Interfaces:** Interface `Priorizavel` implementada por `Chamado` para padronizar o escalonamento de prioridade.
- **Records:** `HistoricoAtendimento` utilizado para armazenar registros imutáveis de movimentação dos chamados.
- **Coleções:** Uso de `HashMap` para indexação rápida por CPF e `ArrayList` para armazenamento de chamados e históricos.
- **Tratamento de Exceções:** Exceções personalizadas (`DadosInvalidosException`, `EntidadeNaoEncontradaException`, `OperacaoChamadoException`).

## Execução

1. Certifique de ter o **Java JDK 17** ou superior instalado.
2. Compile os arquivos a partir da pasta `src`:
   ```bash
   javac -encoding UTF-8 -d out src/br/com/chamados/exception/*.java src/br/com/chamados/util/*.java src/br/com/chamados/model/*.java src/br/com/chamados/service/*.java src/br/com/chamados/Main.java

   java -cp out br.com.chamados.Main