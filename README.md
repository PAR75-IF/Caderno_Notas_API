# Caderno de Notas — API REST

Trabalho de Linguagem de Programação II: API REST em Spring Boot com três CRUDs (**Usuário**, **Caderno** e **Nota**) e validação dos campos. Os testes estão numa coleção do Insomnia.

## Tecnologias

- Java 17 e Spring Boot 4.1.2 (Spring Web, Spring Data JPA e Bean Validation)
- MySQL 8 ou mais novo
- Maven
- Insomnia, para testar a API

## Entidades

| Entidade | Atributos | Relacionamento |
|---|---|---|
| Usuario | id, username, senha, admin | tem vários cadernos |
| Caderno | id, nome, descricao, dataCriacao | pertence a um usuário e tem várias notas |
| Nota | id, titulo, conteudo, dataCriacao | pertence a um caderno |

A `dataCriacao` é preenchida pela própria API no cadastro. Ao excluir um usuário, os cadernos e as notas dele também são excluídos (ON DELETE CASCADE).

## Validações

- **Usuario:** `username` obrigatório, de 3 a 45 caracteres e sem repetição; `senha` obrigatória, de 8 a 100 caracteres. A senha nunca aparece nas respostas.
- **Caderno:** `nome` obrigatório, com até 45 caracteres; `descricao` com até 255; `usuario` obrigatório e existente.
- **Nota:** `titulo` obrigatório, com até 200 caracteres; `conteudo` com até 1000; `caderno` obrigatório e existente.

## Endpoints

| Método | Caminho | Ação | Resposta de sucesso |
|---|---|---|---|
| POST | `/usuarios` | cria | 201 Created |
| GET | `/usuarios` | lista todos | 200 OK |
| GET | `/usuarios/{id}` | busca um | 200 OK |
| PUT | `/usuarios/{id}` | atualiza | 200 OK |
| DELETE | `/usuarios/{id}` | exclui | 204 No Content |

`/cadernos` e `/notas` têm os mesmos cinco endpoints.

Respostas de erro:

- **400 Bad Request:** dados inválidos, com uma mensagem para cada campo errado.
- **404 Not Found:** registro não encontrado.
- **409 Conflict:** valor repetido (username já usado).

Exemplo de corpo para criar um caderno:

```json
{
  "nome": "Faculdade",
  "descricao": "Anotações de LP II",
  "usuario": { "id": 1 }
}
```

## Como rodar no Windows

### 1. Instale os programas

| Programa | Onde baixar |
|---|---|
| JDK 17 (Eclipse Temurin) | https://adoptium.net |
| Eclipse IDE for Java Developers (já vem com o Maven) | https://www.eclipse.org/downloads |
| MySQL Community Server (instalador MSI para Windows) | https://dev.mysql.com/downloads/mysql/ |
| MySQL Workbench | https://dev.mysql.com/downloads/workbench/ |
| Insomnia | https://insomnia.rest/download |

### 2. Configure o MySQL durante a instalação

No fim da instalação do MySQL Server abre a configuração do servidor (MySQL Configurator). Nela:

1. Deixe a porta **3306**.
2. Em **Accounts and Roles**, defina a senha do **root** e guarde essa senha.
3. Em **Windows Service**, deixe marcados **Configure MySQL Server as a Windows Service** e **Start the MySQL Server at System Startup**. Assim o MySQL liga sozinho junto com o Windows.
4. Avance até o fim e clique em **Execute** e depois em **Finish**.

### 3. Crie o banco e o usuário da API

1. Abra o **MySQL Workbench** e clique na conexão **Local instance MySQL**. Se ela não aparecer, clique no **+** ao lado de *MySQL Connections* e crie uma com **Hostname** `127.0.0.1`, **Port** `3306` e **Username** `root`.
2. Digite a senha do root.
3. Na aba de consulta (**Query 1**), cole os comandos abaixo e aperte **Ctrl+Shift+Enter** (ou clique no ícone de raio) para executar:

```sql
CREATE DATABASE IF NOT EXISTS Caderno_Notas CHARACTER SET utf8mb4;
CREATE USER IF NOT EXISTS 'caderno'@'localhost' IDENTIFIED BY 'Caderno-de-Notas-2026';
GRANT ALL PRIVILEGES ON Caderno_Notas.* TO 'caderno'@'localhost';
```

A API se conecta ao banco com esse usuário. A configuração fica em `src/main/resources/application.properties`.

### 4. Abra o projeto no Eclipse

1. Nesta página do GitHub, clique em **Code > Download ZIP**.
2. Extraia o arquivo: botão direito > **Extrair Tudo**.
3. No Eclipse, use **File > Import > Maven > Existing Maven Projects** e clique em **Next**.
4. Em **Root Directory**, clique em **Browse**, escolha a pasta extraída e clique em **Finish**.
5. Espere a barra de progresso, no canto inferior direito, terminar. Na primeira vez o Maven baixa as bibliotecas, então é preciso estar conectado à internet.

### 5. Rode a API

1. Em `src/main/java`, no pacote `br.edu.ifsuldeminas.caderno_notas`, clique com o botão direito em `CadernoNotasApplication.java` e escolha **Run As > Java Application**.
2. Se o Firewall do Windows perguntar, clique em **Permitir acesso**.
3. Espere aparecer `Started CadernoNotasApplication` no Console. A API fica em `http://localhost:8080`, e as tabelas são criadas sozinhas no banco.

### 6. Teste no Insomnia

1. No Insomnia, clique em **Import**, escolha **File** e selecione o arquivo `insomnia/Insomnia_Caderno_Notas.yaml`, que está na pasta do projeto.
2. Rode as requisições na ordem das pastas: **1. Usuários**, **2. Cadernos**, **3. Notas** e **4. Exclusões**.
   - Cada requisição tem um teste automático, que aparece na aba *Tests* da resposta.
   - As requisições "Criar…" guardam o id criado para as requisições seguintes.
3. Se o Insomnia avisar que falta `base_url`, aperte **Ctrl+E** e escolha **Base Environment**. Desligue o **Table View** e cole:

```json
{ "base_url": "http://localhost:8080", "usuario_id": 1, "caderno_id": 1, "nota_id": 1 }
```

### Problemas comuns

| Sintoma | Solução |
|---|---|
| `Access denied for user 'caderno'` | Rode de novo os comandos do passo 3, conectado como `root`. |
| `Communications link failure` | O MySQL está parado. Aperte **Win + R**, digite `services.msc`, clique com o botão direito no serviço do MySQL (por exemplo **MySQL84** ou **MySQL80**) e escolha **Iniciar**. |
| `Public Key Retrieval is not allowed` | Confira se a URL do `application.properties` termina com `allowPublicKeyRetrieval=true`. |
| `Port 8080 was already in use` | Já tem outra API rodando. Clique no quadrado vermelho do Console para parar e rode de novo. |
| Aviso ou erro de JRE no Eclipse (`JavaSE-17`) | Vá em **Window > Preferences > Java > Installed JREs > Search…** e escolha a pasta `C:\Program Files\Eclipse Adoptium`. |

## Diagramas

A pasta `diagramas/` tem o diagrama entidade-relacionamento e o diagrama de classes.