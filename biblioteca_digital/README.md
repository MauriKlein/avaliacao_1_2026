# Desafio Biblioteca Digital

## Descrição

Desenvolva uma API REST para gerenciamento de livros cadastrados em uma biblioteca digital.

O sistema deve permitir cadastrar, consultar, atualizar e remover livros, além de controlar automaticamente sua disponibilidade para empréstimo.
Inicialmente, crie um banco de dados com o nome biblioteca e configure a aplicação para utilizá-lo.
---

# Entidade Principal

## Livro

| Campo                | Tipo      | Regras                                |
| -------------------- |-----------| ------------------------------------- |
| id                   | Long      | Gerado automaticamente                |
| titulo               | String    | Obrigatório, mínimo 5 caracteres      |
| autor                | String    | Obrigatório, mínimo 3 caracteres      |
| isbn                 | String    | Obrigatório, exatamente 13 caracteres |
| quantidadeExemplares | Integer   | Deve ser maior ou igual a 0           |
| quantidadeDisponivel | Integer   | Deve ser maior ou igual a 0           |
| dataCadastro         | LocalDate | Gerado automaticamente                |
| statusLivro          | Status    | Gerado automaticamente                |

---

# Regras de Negócio

O campo `statusLivro` deve ser um Enum e deve ser calculado automaticamente:

| Condição                         | Status             |
| -------------------------------- | ------------------ |
| quantidadeDisponivel = 0         | INDISPONIVEL       |
| quantidadeDisponivel entre 1 e 2 | ULTIMOS_EXEMPLARES |
| quantidadeDisponivel maior que 2 | DISPONIVEL         |

O cliente nunca deve informar o status.

---

# DTOs

## LivroRequestDTO

Utilizado para cadastro e atualização.

### Campos

| Campo                | Tipo    |
| -------------------- | ------- |
| titulo               | String  |
| autor                | String  |
| isbn                 | String  |
| quantidadeExemplares | Integer |
| quantidadeDisponivel | Integer |

---

### Validações Obrigatórias

Utilize:

```java
@NotBlank
```

```java
@Size
```

```java
@Min
```

---

### Regras

#### Título

* Obrigatório
* Mínimo 5 caracteres
* Máximo 100 caracteres

#### Autor

* Obrigatório
* Mínimo 3 caracteres

#### ISBN

* Obrigatório
* Deve conter exatamente 13 números

Exemplo válido:

```text
9788532530783
```

#### Quantidade de Exemplares

* Deve ser maior ou igual a zero

#### Quantidade Disponível

* Deve ser maior ou igual a zero

---

## LivroResponseDTO

Utilizado para retorno da API.

### Campos

| Campo                | Tipo    |
| -------------------- |---------|
| id                   | Long    |
| titulo               | String  |
| autor                | String  |
| isbn                 | String  |
| quantidadeDisponivel | Integer |
| statusLivro          | Status  |

---

### Regras

Não retornar:

* quantidadeExemplares
* dataCadastro

---

# Endpoints Obrigatórios

## 1. Cadastrar livro

### POST `api/livros`

### Recebe

```json
{
  "titulo": "Java Moderno",
  "autor": "João Silva",
  "isbn": "9788532530783",
  "quantidadeExemplares": 10,
  "quantidadeDisponivel": 10
}
```

### Retorna

`LivroResponseDTO`

### Regras

* Validar todos os campos.
* Gerar data de cadastro automaticamente.
* Gerar status automaticamente.

---

## 2. Buscar todos os livros

### GET `api/livros`

### Retorna

Lista de `LivroResponseDTO`

### Regra adicional

Retornar ordenado pelo título.

---

## 3. Buscar livro por ID

### GET `api/livros/{id}`

### Retorna

`LivroResponseDTO`

### Regras

* Retornar erro caso o ID não exista.

---

## 4. Atualizar livro

### PUT `api/livros/{id}`

### Recebe

`LivroRequestDTO`

### Retorna

`LivroResponseDTO`

### Regras

* Validar todos os campos.
* Recalcular o status automaticamente.
* Retornar erro caso o ID não exista.

---

## 5. Remover livro

### DELETE `api/livros/{id}`

### Regras

* Retornar erro caso o ID não exista.

---

## 6. Buscar livros por autor

### GET `api/livros/autor/{nomeAutor}`

### Exemplo

```http
GET api/livros/autor/Machado
```

### Retorna

Lista de `LivroResponseDTO`

### Regras

* Buscar por parte do nome do autor.
* Ignorar maiúsculas e minúsculas.

---

# Estrutura Esperada

```text
controller
service
repository
entity
dto
handler
```

---

# Repository

O repositório deve possuir um método customizado:

```java
List<Livro> findByAutorContainingIgnoreCase(String autor);
```

---

# Tratamento de Erros

Implemente tratamento global utilizando:

```java
@ControllerAdvice
```

e

```java
@ExceptionHandler
```

A API deve retornar mensagens claras de erro.

---

# Desafios Extras (Vale pontos bônus)

## Desafio 1

Impedir cadastro de ISBN duplicado.

---

## Desafio 2

Criar endpoint para retornar apenas livros disponíveis.

```http
GET api/livros/disponiveis
```

---

## Desafio 3

Criar endpoint que retorna a quantidade total de livros cadastrados.

```http
GET api/livros/estatisticas/total
```

Resposta:

```json
{
  "totalLivros": 57
}
```
