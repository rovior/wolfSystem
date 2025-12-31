package com.projeto.sistema.controller;

import com.projeto.sistema.modelos.Venda;
import com.projeto.sistema.repositorios.ClienteRepositorio;
import com.projeto.sistema.repositorios.FuncionarioRepositorio;
import com.projeto.sistema.repositorios.VendaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;


@Controller
public class VendaControle {

    @Autowired
    private VendaRepositorio vendaRepositorio;

    @Autowired
    private ClienteRepositorio clienteRepositorio;

    @Autowired
    private FuncionarioRepositorio funcionarioRepositorio;

    // Abre o formulário de cadastro de venda
    @GetMapping("/efetuarVenda")
    public ModelAndView cadastrar(){
        ModelAndView mv = new ModelAndView("administrativo/vendas/cadastro");
        mv.addObject("venda", new Venda());

        // Precisamos enviar a lista de cliente e funcionario para o select do HTML
        mv.addObject("listaClientes", clienteRepositorio.findAll());
        mv.addObject("listaFuncionarios", funcionarioRepositorio.findAll());
        return mv;
    }

    // Recebe os dados do formulario e salva no banco
    @PostMapping("/salvarVenda")
    public ModelAndView salvar(@ModelAttribute Venda venda, BindingResult result){
        if(result.hasErrors()){
            ModelAndView mv = new ModelAndView(("administrativo/vendas/cadastro"));
            mv.addObject("venda", venda);
            mv.addObject("listaClientes", clienteRepositorio.findAll());
            mv.addObject("listaFuncionarios", funcionarioRepositorio.findAll());
            return mv;
        }
        vendaRepositorio.saveAndFlush(venda);
        return new ModelAndView("redirect:/listaVendas");
    }


//bem esse outro metodo ja joga direto para a lista de vendas, oque é diferente dos outros
    // cadastros e ate que bem mais pratico
    @GetMapping("/listaVendas")
        public ModelAndView listar(){
            ModelAndView mv = new ModelAndView("administrativo/vendas/lista");
            // Buscar todas as vendas no banco de dados e enviar para o HTML
            mv.addObject("listaVendas", vendaRepositorio.findAll());
            return mv;
        }
    }

