# ProjetoApostasFutebol

Sistema de apostas de futebol em Java (Maven), com interface Swing.

## Repositorio

Repositorio publico para correcao:

- https://github.com/gu1lh3rm3s0rd1/java_project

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

Opcao recomendada (sem depender de plugin Maven adicional):

```bash
mvn -DskipTests clean compile
java -cp target/classes com.mycompany.projetoapostasfutebol.ProjetoApostasFutebol
```

Opcao com plugin Maven (se preferir):

```bash
mvn exec:java -Dexec.mainClass=com.mycompany.projetoapostasfutebol.ProjetoApostasFutebol
```

## Solucao de problemas comuns

1. Erro "mvn nao e reconhecido":
- Instale o Maven e adicione o `bin` ao PATH do sistema.
- Feche e abra o terminal novamente.
- No Windows, confirme com: `mvn -v`

2. Versao de Java incorreta:
- Verifique com `java -version`.
- Configure o JAVA_HOME para uma JDK 11+.

3. Dependencias nao baixam:
- Verifique conexao com internet/proxy.
- Rode `mvn -U clean test` para forcar atualizacao de dependencias.
