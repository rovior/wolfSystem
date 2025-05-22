package com.projeto.sistema.controller;

import com.projeto.sistema.modelos.Estado;
import com.projeto.sistema.repositorios.EstadoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class EstadoControle{
    @Autowired
    private EstadoRepositorio estadoRepositorio;

    @GetMapping("/cadastroEstado")
    public ModelAndView cadastrar(@ModelAttribute Estado estado) {
        ModelAndView mv = new ModelAndView("administrativo/estados/cadastro");
        mv.addObject("estado", estado);
        return mv;
    }

    @PostMapping("/salvarEstado")
    public ModelAndView salvar(@ModelAttribute Estado estado, BindingResult result) {
        if (result.hasErrors()) {
            return cadastrar(estado);
        }
        estadoRepositorio.saveAndFlush(estado);
        return cadastrar(new Estado());
    }

}

/*
package com.projeto.sistema.controller;

import com.projeto.sistema.modelos.Estado;
import com.projeto.sistema.repositorios.EstadoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.Optional;

@Controller
public class EstadoControle {

    @Autowired
    private EstadoRepositorio estadoRepositorio;

    @GetMapping("/cadastroEstado")
    public ModelAndView cadastrar(@ModelAttribute Estado estado) {
        ModelAndView mv = new ModelAndView("administrativo/estados/cadastro");
        mv.addObject("estado", estado);
        return mv;
    }

    @GetMapping("/listaEstados")
    public ModelAndView listar() {
        ModelAndView mv = new ModelAndView("administrativo/estados/lista");
        mv.addObject("listaEstados", estadoRepositorio.findAll());
        return mv;
    }

    @GetMapping("/editarEstado/{id}")
    public ModelAndView editar(@PathVariable("id") Long id) {
        Optional<Estado> estado = estadoRepositorio.findById(id);
        if (estado.isPresent()) {
            return cadastrar(estado.get());
        } else {
            // Lidar com a situação em que o estado não é encontrado
            return listar(); // ou redirecionar para uma página de erro
        }
    }

    @GetMapping("/removerEstado/{id}")
    public ModelAndView remover(@PathVariable("id") Long id) {
        Optional<Estado> estado = estadoRepositorio.findById(id);
        if (estado.isPresent()) {
            estadoRepositorio.delete(estado.get());
        }
        return listar();
    }

    @PostMapping("/salvarEstado")
    public ModelAndView salvar(@ModelAttribute Estado estado, BindingResult result) {
        if (result.hasErrors()) {
            return cadastrar(estado);
        }
        estadoRepositorio.saveAndFlush(estado);
        return cadastrar(new Estado());
    }
}


 */




/*

```java
@GetMapping("/cadastroEstado")
```
### ✅ O que é?
* Uma **anotação** do **Spring Framework** que indica que esse
método deve responder a uma **requisição HTTP GET**.

### ✅ De onde vem?
* Vem do pacote:
  ```java
  import org.springframework.web.bind.annotation.GetMapping;
  ```

### ✅ O que significa o parâmetro `"/cadastroEstado"`?
* Significa que, quando o navegador acessar a URL:
  ```
  http://localhost:8080/cadastroEstado
  ```
  ou similar, esse método será executado.

---
```java
public ModelAndView cdastrar(Estado estado) {
```
### ✅ `public`
* Modificador de acesso → pode ser acessado de qualquer lugar.

### ✅ `ModelAndView`
* Classe do **Spring MVC**.
* Serve para encapsular **dois elementos** importantes:
  1. **Model** → dados que serão enviados para a **view** (a página).
  2. **View** → o nome da **página** (template) que será renderizada.

### ✅ `cadastrar`
* Nome do método.
* ⚠️ Parece que está escrito errado. O correto seria: `cadastrar`.

### ✅ `(Estado estado)`
* Parâmetro do método.
* O Spring automaticamente instancia ou popula esse objeto,
 caso a requisição traga parâmetros correspondentes.
* Por exemplo: se na URL ou no formulário tiver campos
`nome=SP` ou `sigla=SP`, eles serão preenchidos no `Estado estado`.

### ✅ De onde vem `Estado`?
* `Estado` é uma **classe** ou **entidade** que você criou
no seu projeto, representando o conceito de um estado
brasileiro, por exemplo.

---
```java
ModelAndView mv = new ModelAndView("administrativo/estados/cdastro");
```

### ✅ O que faz?
* Cria um objeto `ModelAndView` chamado `mv`.
* O argumento `"administrativo/estados/cdastro"` indica
 o **caminho da view** (página) que será renderizada.

### ✅ Sobre o caminho:
* O Spring busca o arquivo `cdastro.html`,
`cdastro.jsp` ou outro, dependendo da configuração
do seu **template engine** (por exemplo: Thymeleaf, JSP, etc.).
* O caminho completo seria algo como:
  `/templates/administrativo/estados/cdastro.html`

### ⚠️ Atenção:
* Aqui também parece ter um erro de digitação:
`"cdastro"` → o correto talvez seja `"cadastro"`.

---
```java
mv.addObject("estado", estado);
```

### ✅ O que faz?
* Adiciona um **objeto** ao **model** que será passado para a view.
* `"estado"` → é o nome que será usado na view para acessar o objeto.
  Exemplo no Thymeleaf:

  ```html
  <input th:field="*{nome}" />
  ```
* `estado` → é o objeto que o método recebeu como parâmetro.

### ✅ Resultado:
Na view, você poderá acessar `estado.nome`, `estado.sigla` etc.
---
```java
return mv;
```

### ✅ O que faz?
* Retorna o `ModelAndView` criado, indicando:
  * Qual **página** será renderizada.
  * Quais **dados** (model) ela terá disponíveis.

---

## ✅ **Resumo final**:
| Parte do código                                                         | O que é e o que faz?                                                        |
| ----------------------------------------------------------------------- | --------------------------------------------------------------------------- |
| `@GetMapping("/cadastroEstado")`                                        | Define que este método responde a requisições GET na URL `/cadastroEstado`. |
| `public ModelAndView cdastrar(Estado estado)`                           | Método público que recebe um objeto `Estado` e retorna um `ModelAndView`.   |
| `ModelAndView mv = new ModelAndView("administrativo/estados/cdastro");` | Cria o objeto que vai indicar qual página será exibida.                     |
| `mv.addObject("estado", estado);`                                       | Passa o objeto `Estado` para ser usado na página.                           |
| `return mv;`                                                            | Devolve o `ModelAndView` com a página e os dados.                           |

---

## ✅ **Exemplo de fluxo completo**:
1. Usuário acessa:
   ```
   http://localhost:8080/cadastroEstado
   ```

2. O Spring executa o método `cdastrar(Estado estado)`.
3. Cria a view: `administrativo/estados/cdastro`.
4. Passa um objeto `estado` para a view.
5. A página é exibida com os campos do estado prontos para preencher ou editar.
---

 */