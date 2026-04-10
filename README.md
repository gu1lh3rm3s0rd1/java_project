# ProjetoApostasFutebol

Sistema de apostas de futebol em Java (Maven), com interface Swing.

## Requisitos

- Java 11 ou superior
- Maven 3.8+ (comando `mvn` disponível no terminal)
- Git

## Clonar o projeto

```bash
git clone <URL_DO_REPOSITORIO>
cd ProjetoApostasFutebol
```

## Instalar dependencias

Nao e necessario instalar dependencias manualmente.
O Maven baixa tudo automaticamente na primeira compilacao/teste.

## Compilar o projeto

```bash
mvn clean compile
```

## Rodar os testes

```bash
mvn test
```

## Gerar o pacote

```bash
mvn clean package
```

## Executar a aplicacao

O projeto ja define a classe principal no `pom.xml`.

```bash
mvn exec:java
```

## Solucao de problemas comuns

1. Erro "mvn nao e reconhecido":
- Instale o Maven e adicione o `bin` ao PATH do sistema.
- Feche e abra o terminal novamente.

2. Versao de Java incorreta:
- Verifique com `java -version`.
- Configure o JAVA_HOME para uma JDK 11+.

3. Dependencias nao baixam:
- Verifique conexao com internet/proxy.
- Rode `mvn -U clean test` para forcar atualizacao de dependencias.
