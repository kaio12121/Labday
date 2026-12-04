# Labday - Agendamento de Laboratórios

Sistema em Java (Swing) com banco MySQL para agendar laboratórios de Informática, Ciências, Física e Engenharia nos campus Paulista, Vila Olímpia e Mooca.

## Autores

Theo, Kaio e Bernardo

## O problema

Laboratórios compartilhados por vários cursos sofrem com conflito de horário e falta de controle de uso. O Labday permite reservar um laboratório por data e horário, impede que dois agendamentos se cruzem e limita o tempo de uso de cada reserva.

## Funcionalidades

- Cadastro, login (RA e senha) e recuperação de senha.
- Agendamentos: criar, listar, editar e cancelar.
- Consulta de laboratórios e disciplinas.
- Limite de 2 horas por agendamento para todos os perfis (aluno, professor e técnico).
- Bloqueio automático de dois agendamentos no mesmo laboratório, no mesmo dia e em horários que se cruzam.

## Requisitos

- JDK 17 ou mais novo
- MySQL Server 8.0.16 ou mais novo (as regras `CHECK` do banco não funcionam em versões anteriores)
- MySQL Workbench (opcional, para rodar o script)
- Driver MySQL Connector/J na pasta `lib`

## Como executar

1. **Criar o banco:** abra o `Banco.sql` no MySQL Workbench e rode o arquivo inteiro (sem selecionar nada). O script apaga e recria o banco `labday`, com tabelas, regras, triggers e dados iniciais.
2. **Configurar a senha do MySQL:** na pasta do projeto, crie um arquivo chamado `.env` com uma linha: `MYSQL_PASSWORD=sua_senha`. Esse arquivo não deve ir para o GitHub (veja o `.gitignore`).
3. **Executar:** rode a classe principal do projeto, a que abre a tela de login, pelo VS Code.
4. **Primeiro acesso:** clique em "Cadastrar" e crie um usuário.

## Banco de dados

| Tabela | Para que serve |
|---|---|
| `laboratorios` | Laboratórios (tipo, capacidade, campus, andar e sala) |
| `usuarios` | Usuários com RA, e-mail, perfil e senha |
| `disciplinas` | Cursos ou disciplinas e o tipo de laboratório que usam |
| `agendamentos` | Reservas de laboratório (usuário, laboratório, disciplina, data e horário) |
| `limites_uso` | Tempo máximo de cada reserva, por perfil |

Regras garantidas pelo próprio banco:

- RA e e-mail únicos; sala única dentro de cada campus.
- O andar precisa existir no campus (Mooca até o 7º, Paulista até o 14º, Vila Olímpia até o 10º).
- O horário final precisa ser depois do inicial.
- Dois agendamentos no mesmo laboratório, no mesmo dia e em horários que se cruzam são recusados por triggers.

## Estrutura do projeto

- `src/`: código-fonte Java
- `lib/`: driver do MySQL
- `Banco.sql`: script de criação do banco