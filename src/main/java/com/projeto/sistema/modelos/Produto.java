/*

package com.projeto.sistema.modelos;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name = "produto")
public class Produto implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String nome;
    private String codigoBarras;
    private String unidadeMedida;
    private Double estoque = 0.00;
    private Double precoCusto = 0.00;;
    private Double precoVenda = 0.00;;
    private Double lucro = 0.00;;
    private Double margemLucro = 0.00;;

    public Long getId() {return id;    }
    public void setId(Long id) {this.id = id;    }

    public String getNome() {return nome;    }
    public void setNome(String nome) {this.nome = nome;    }

    public String getCodigoBarras() {return codigoBarras;    }
    public void setCodigoBarras(String codigoBarras) {this.codigoBarras = codigoBarras;    }

    public String getUnidadeMedida() {return unidadeMedida;    }
    public void setUnidadeMedida(String unidadeMedida) {this.unidadeMedida = unidadeMedida;    }

    public Double getEstoque() {return estoque;    }
    public void setEstoque(Double estoque) {this.estoque = estoque;    }

    public Double getPrecoCusto() {return precoCusto;    }
    public void setPrecoCusto(Double precoCusto) {this.precoCusto = precoCusto;    }

    public Double getPrecoVenda() {
        return precoVenda;
    }

    public void setPrecoVenda(Double precoVenda) {
        this.precoVenda = precoVenda;
    }

    public Double getLucro() {
        return lucro;
    }

    public void setLucro(Double lucro) {
        this.lucro = lucro;
    }

    public Double getMargemLucro() {
        return margemLucro;
    }

    public void setMargemLucro(Double margemLucro) {
        this.margemLucro = margemLucro;
    }

}


 */