# Círculo

Heloísa Barreiros da Silva

Yasmin Sanchez

O **Círculo** é uma comunidade educacional e de acolhimento onde as integrantes compartilham publicações sobre saúde feminina, bem-estar emocional, maternidade, autocuidado e rede de apoio.

Projeto acadêmico da disciplina de **Laboratório de Programação**. É composto por um aplicativo mobile em React Native (Expo) e uma API REST em Java com Spring Boot e MySQL.


## Funcionalidades

- Listar publicações
- Cadastrar, editar e excluir publicações (com confirmação antes de excluir)
- Ver os detalhes de uma publicação
- Pesquisar por título (sem diferenciar maiúsculas e minúsculas)
- Filtrar por categoria
- Ordenar por título ou por data de publicação, em ordem crescente ou decrescente
- Publicar de forma anônima
- Mensagens de validação e de erro em português

## Tecnologias

| Camada    | Tecnologias |
|-----------|-------------|
| Back-end  | Java 25, Spring Boot 4.1 (Web MVC, Data JPA, Validation), Maven |
| Banco     | MySQL |
| Front-end | React Native 0.88, Expo SDK 58, React Navigation 7 |

## Estrutura do projeto

```
.
├── backend/                     API REST (Spring Boot)
│   ├── banco.sql                script de criação do banco com dados de exemplo
│   ├── pom.xml
│   └── src/main/java/br/com/circulo/
│       ├── controller/          PublicacaoController (endpoints /api/publicacoes)
│       ├── service/             regras de negócio
│       ├── repository/          acesso ao banco (Spring Data JPA)
│       ├── model/               Publicacao, Categoria, StatusPublicacao
│       └── exception/           ApiExceptionHandler e PublicacaoNaoEncontrada
└── frontend/                    aplicativo mobile (Expo)
    ├── App.js                   navegação entre as telas
    └── src/
        ├── api/                 chamadas à API
        ├── components/          componentes reutilizáveis
        ├── constants/           categorias e status com seus rótulos
        ├── screens/             Lista, Detalhes, Formulário e Sobre
        ├── config.js            endereço da API
        └── theme.js             cores do app
```

## Como executar

### Pré-requisitos

- JDK 25
- MySQL 8 ou superior
- Node.js (LTS) e npm
- App **Expo Go** no celular, ou um emulador Android/iOS

### 1. Banco de dados

Execute o script [backend/banco.sql](backend/banco.sql) no MySQL. Ele cria o banco `circulo_mobile`, a tabela `publicacao` e insere algumas publicações de exemplo


### 2. Back-end

A API se conecta ao MySQL em `localhost:3306` com o usuário `root`. A senha é lida da variável de ambiente `DB_PASSWORD` (veja [application.properties](backend/src/main/resources/application.properties)).

No PowerShell (Windows):

```powershell
cd backend
$env:DB_PASSWORD = "sua_senha"
.\mvnw.cmd spring-boot:run
```

No Linux/macOS:

```bash
cd backend
DB_PASSWORD=sua_senha ./mvnw spring-boot:run
```

A API fica disponível em `http://localhost:8090/api/publicacoes`.

### 3. Front-end

Edite [frontend/src/config.js](frontend/src/config.js) e troque o IP pelo endereço da máquina onde a API está rodando. O celular e o computador precisam estar na mesma rede Wi-Fi:

```js
export const API_URL = 'http://SEU_IP:8090/api/publicacoes';
```

Para descobrir o IP, use `ipconfig` (Windows, campo "Endereço IPv4" do adaptador Wi-Fi) ou `ifconfig` / `ip addr` (Linux/macOS).

> **Atenção:** esse IP é o endereço do computador na rede local e **muda quando você troca de rede** (casa, faculdade, roteador do celular), e às vezes até na mesma rede. Sempre que o app mostrar "Não foi possível conectar ao servidor.", confira o IP atual e atualize o `config.js`.

| Onde o app está rodando | Endereço a usar |
|-------------------------|-----------------|
| Celular físico (Expo Go) | IP do computador na rede, ex.: `http://192.168.1.21:8090/...` |
| Emulador Android         | `http://10.0.2.2:8090/...` (aponta para o computador) |
| Simulador iOS ou navegador (`npm run web`) | `http://localhost:8090/...` |


Depois instale as dependências e inicie o app:

```bash
cd frontend
npm install
npm start
```

Leia o QR Code com o Expo Go ou pressione `a` (Android) / `i` (iOS) para abrir no emulador.

## API

URL base: `http://localhost:8090/api/publicacoes`

| Método | Rota    | Descrição                      | Resposta de sucesso |
|--------|---------|--------------------------------|---------------------|
| GET    | `/`     | Lista as publicações           | `200 OK`            |
| GET    | `/{id}` | Busca uma publicação pelo id   | `200 OK`            |
| POST   | `/`     | Cadastra uma nova publicação   | `201 Created`       |
| PUT    | `/{id}` | Atualiza uma publicação        | `200 OK`            |
| DELETE | `/{id}` | Exclui uma publicação          | `204 No Content`    |

### Parâmetros da listagem (GET `/`)

| Parâmetro   | Valores                         | Padrão          |
|-------------|---------------------------------|-----------------|
| `titulo`    | parte do título a pesquisar     | —               |
| `categoria` | uma das categorias abaixo       | —               |
| `sort`      | `titulo` ou `dataPublicacao`    | `dataPublicacao`|
| `direction` | `asc` ou `desc`                 | `desc`          |

Exemplo: `GET /api/publicacoes?categoria=AUTOCUIDADO&sort=titulo&direction=asc`

### Publicação

```json
{
  "titulo": "Minha rotina de autocuidado",
  "autora": "Ana",
  "anonima": false,
  "categoria": "AUTOCUIDADO",
  "status": "PUBLICADA",
  "conteudo": "Reservo quinze minutos por dia só para mim e isso mudou minha semana.",
  "tags": "autocuidado, rotina"
}
```

| Campo            | Regras |
|------------------|--------|
| `titulo`         | obrigatório, de 5 a 100 caracteres |
| `autora`         | opcional, até 80 caracteres |
| `anonima`        | `true` ou `false` (padrão `false`) |
| `categoria`      | obrigatória: `SAUDE_MENSTRUAL`, `BEM_ESTAR_EMOCIONAL`, `MATERNIDADE`, `AUTOCUIDADO`, `ALIMENTACAO`, `REDE_DE_APOIO`, `INFORMACAO_EDUCATIVA` |
| `status`         | obrigatório: `RASCUNHO`, `PUBLICADA`, `ARQUIVADA` |
| `conteudo`       | obrigatório, de 20 a 2000 caracteres |
| `tags`           | opcional, até 150 caracteres |
| `dataPublicacao` | preenchida pela API no momento do cadastro |

O `id` é gerado pelo banco. A `dataPublicacao` não é alterada na edição.

### Erros

Todos os erros seguem o mesmo formato:

```json
{
  "timestamp": "2026-11-30T10:00:00",
  "status": 400,
  "mensagem": "Existem campos inválidos.",
  "erros": {
    "titulo": "O título deve possuir entre 5 e 100 caracteres."
  }
}
```

