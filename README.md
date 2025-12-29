# AprovadosApp

Sistema simples para cadastro de aprovados em concursos, composto por um backend em Spring Boot (com banco H2) e um frontend estático em HTML, CSS e JavaScript que envia dados via multipart/form-data.

## Descrição do Sistema

- Backend expõe endpoints REST para cadastrar e listar aprovados.
- Upload de imagem é suportado via `MultipartFile`; o arquivo é salvo localmente e o caminho é persistido.
- Banco H2 em memória, com console habilitado para inspeção.
- Frontend simples, sem frameworks, servindo um formulário que envia os dados ao backend.

## Tecnologias Utilizadas

- Java 21
- Spring Boot (Web, Data JPA, Validation)
- H2 Database
- Lombok
- HTML, CSS e JavaScript (frontend estático)

## Requisitos para Rodar o Projeto

- Java JDK 21 instalado e configurado no PATH
- Maven 3.9+ instalado
## Como executar o projeto

1. Pré-requisitos:
   - Java JDK 21 instalado
   - Maven 3.9+ instalado

2. Comandos para rodar a aplicação:
   - Passo 1 – Clonar ou extrair o projeto:
     - `git clone <url-do-repositorio>`
     - ou extrair o arquivo zip
   - Passo 2 – Acessar a pasta do projeto:
     - `cd nome-do-projeto`
   - Passo 3 – Compilar o projeto:
     - `mvn clean install`
   - Passo 4 – Executar a aplicação:
     - `mvn spring-boot:run`
   - Alternativa para execução via JAR:
     - `mvn clean package`
     - `java -jar target/nome-do-projeto.jar`

3. Porta padrão:
   - `http://localhost:8080`

## Acesso ao Banco H2

- URL do console: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- Usuário: `sa`
- Senha: (vazio)

## Como Testar a Aplicação

1. Abra o frontend: `http://localhost:8080/`
2. Preencha o formulário com:
   - Nome (texto)
   - Email (email)
   - Telefone (texto)
   - Concursos aprovados (texto, multiline)
   - Imagem (arquivo opcional)
3. Clique em Enviar. Uma mensagem de sucesso/erro será exibida.
4. Para validar os dados salvos:
   - Abra o console H2 e conecte-se com as credenciais acima.
   - Consulte a tabela `APROVADOS`.

## Estrutura de Pastas do Projeto

```
AprovadosApp/
├─ pom.xml
├─ src/
│  ├─ main/
│  │  ├─ java/
│  │  │  └─ com/aprovadosapp/backend/
│  │  │     ├─ AprovadosAppBackendApplication.java
│  │  │     ├─ config/
│  │  │     │  └─ AppConfig.java
│  │  │     ├─ controller/
│  │  │     │  └─ AprovadoController.java
│  │  │     ├─ service/
│  │  │     │  ├─ AprovadoService.java
│  │  │     │  └─ StudentService.java
│  │  │     ├─ repository/
│  │  │     │  ├─ AprovadoRepository.java
│  │  │     │  └─ StudentRepository.java
│  │  │     ├─ model/
│  │  │     │  ├─ Aprovado.java
│  │  │     │  └─ Student.java
│  │  │     └─ dto/
│  │  │        └─ StudentDTO.java
│  │  └─ resources/
│  │     ├─ application.properties
│  │     └─ static/
│  │        ├─ index.html
│  │        ├─ styles.css
│  │        └─ app.js
```

## Observações Finais

- CORS está habilitado para `/api/**` permitindo integração do frontend hospedado no mesmo servidor ou origem diferente.
- O upload salva arquivos no diretório `uploads/` na raiz de execução da aplicação; garanta permissão de escrita.
- Por ser um banco em memória (`jdbc:h2:mem:testdb`), os dados são perdidos ao reiniciar a aplicação. Para persistência em arquivo, altere `spring.datasource.url` para algo como `jdbc:h2:file:./data/aprovadosdb`.
- Dependências e versões estão definidas no [pom.xml](file:///c:\Users\Ricardo Filho\Documents\trae_projects\AprovadosApp\pom.xml).
 - Para parar a aplicação: use `Ctrl+C` no terminal onde está rodando.
 - Possíveis erros comuns e soluções:

 ## Observação importante

O frontend está hospedado no Cloudflare para demonstração visual.

Para testes completos da aplicação (envio de formulário e persistência),
é necessário rodar o backend localmente, pois o banco de dados (H2)
e a API estão configurados para execução local.

   - Porta 8080 em uso: altere a porta com `--server.port=8081` ou libere a porta.
   - Console H2 não conecta: verifique a `JDBC URL` e se a aplicação está rodando.
   - `mvn` não encontrado: instale o Maven 3.9+ e adicione ao PATH.
   - Falha no upload: verifique limites de `spring.servlet.multipart.*` e permissões da pasta `uploads/`.

   link do cloudflare: https://polished-waterfall-2c97.ricardinhofl68.workers.dev
