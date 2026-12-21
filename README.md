# GitHub User Activity

Aplicação de linha de comando em Java que consulta os eventos públicos recentes de um usuário do GitHub e exibe uma descrição das atividades encontradas.

Este projeto é uma solução para o desafio [GitHub User Activity](https://roadmap.sh/projects/github-user-activity) do roadmap.sh.

## Requisitos

- JDK 11 ou superior
- Maven
- Acesso à internet

## Como executar

Abra o terminal na pasta do projeto e informe o username do GitHub:

```powershell
mvn compile exec:java "-Dexec.mainClass=UserActivity" "-Dexec.args=SEU_USERNAME"
```

Por exemplo:

```powershell
mvn compile exec:java "-Dexec.mainClass=UserActivity" "-Dexec.args=rubensdon"
```

O Maven compila o projeto e executa a aplicação. A saída inclui a resposta JSON da API e as atividades formatadas.

## Observações

- A aplicação consulta o endpoint de eventos públicos do GitHub: `https://api.github.com/users/{username}/events`.
- A API não fornece o histórico completo de commits nem atividades privadas; uma lista vazia significa que não há eventos públicos disponíveis para esse usuário no período retornado.
- Eventos de push são exibidos como quantidade de commits no repositório, não como mensagens individuais dos commits.
