package com.projeto.sistema.repositorios;

import com.projeto.sistema.modelos.Estado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EstadoRepositorio extends JpaRepository<Estado, Long> {
    // Não precisa declarar saveAndFlush aqui, já vem do JpaRepository.
}

/*

```java
public interface EstadoRepositorio extends JpaRepository<Estado, Long> {
}
```

---

## ✅ **1. `public`**

* Modificador de acesso.
* Indica que esta interface pode ser **acessada de qualquer lugar** do projeto.
* Exemplo: outras classes ou pacotes podem utilizá-la livremente.

---

## ✅ **2. `interface`**

* Define que você está criando uma **interface**, e não uma classe concreta.
* Uma interface é como um **contrato**: define o que pode ser feito, mas não como.
* No **Spring Data JPA**, usamos interfaces para criar **repositórios** — classes responsáveis por interagir com o **banco de dados**.

---

## ✅ **3. `EstadoRepositorio`**

* É o **nome** da interface.
* Pelo nome, sabemos que ela é um **repositório** que gerencia objetos do tipo `Estado`.

---

## ✅ **4. `extends JpaRepository<Estado, Long>`**

### ➡️ `extends`

* Significa que esta interface **herda** ou **estende** outra interface.
* Aqui, ela estende `JpaRepository`, que já possui **métodos prontos** para manipular dados no banco.

---

### ➡️ `JpaRepository<Estado, Long>`

* Esta é uma **interface genérica** do Spring Data JPA.
* Ao passar os parâmetros `<Estado, Long>`, você está especificando que:

| Parâmetro | Significado                                                                                                                 |
| --------- | --------------------------------------------------------------------------------------------------------------------------- |
| `Estado`  | É a **entidade** que esse repositório irá gerenciar. Por exemplo: salvar, buscar, excluir `Estado`.                         |
| `Long`    | É o tipo do **identificador** (`@Id`) da entidade `Estado`. Se o ID fosse `Integer`, `UUID` ou outro tipo, seria diferente. |

---

### ✅ O que o `JpaRepository` oferece?

Sem escrever nenhum código extra, você já tem os seguintes **métodos prontos**:

| Método                | O que faz                             |
| --------------------- | ------------------------------------- |
| `findAll()`           | Lista todos os registros de `Estado`. |
| `findById(Long id)`   | Busca um `Estado` pelo ID.            |
| `save(Estado estado)` | Salva ou atualiza um `Estado`.        |
| `deleteById(Long id)` | Deleta um `Estado` pelo ID.           |
| `count()`             | Conta quantos registros existem.      |

---

## ✅ **5. Corpo `{ }` vazio**

* Mesmo estando **vazio**, ele já possui todos os métodos herdados de `JpaRepository`.
* Você **não precisa implementar** nenhum método manualmente, a menos que queira criar métodos personalizados.

---

## ✅ **Resumo final:**

| Parte do código                       | Significado                                                                             |
| ------------------------------------- | --------------------------------------------------------------------------------------- |
| `public`                              | Pode ser acessado de qualquer lugar                                                     |
| `interface`                           | É um contrato, não uma implementação                                                    |
| `EstadoRepositorio`                   | Nome da interface, indica que gerencia `Estado`                                         |
| `extends JpaRepository<Estado, Long>` | Herda métodos de CRUD do Spring Data JPA para a entidade `Estado` com ID do tipo `Long` |
| `{ }`                                 | Corpo vazio, pois não é necessário implementar nada manualmente                         |

---

## ✅ **Exemplo de uso:**

```java
@Autowired
private EstadoRepositorio estadoRepositorio;

// Buscar todos os estados:
List<Estado> estados = estadoRepositorio.findAll();

// Salvar um estado:
estadoRepositorio.save(new Estado("SP", "São Paulo"));
```

---

## ✅ **Resumo didático:**

**"Essa interface é um atalho para que o Spring Data crie automaticamente todas as operações básicas de banco de dados para a entidade `Estado`, sem que você precise programá-las."**

---

Se quiser, posso mostrar também **como criar métodos personalizados** nesse repositório, como `findByNome(String nome)`. Quer?
👉 **Sim** ou **Não**?


 */