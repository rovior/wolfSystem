
package com.projeto.sistema.modelos;
import jakarta.persistence.Entity;
import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "estado")
public class Estado implements Serializable{
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String nome;
    private String sigla;

    public Long getId() {return id;    }
    public void setId(Long id) {this.id = id;    }

    public String getNome() {return nome;    }
    public void setNome(String nome) {this.nome = nome;}

    public String getSigla() {return sigla;    }
    public void setSigla(String sigla) {this.sigla = sigla;}
}


/*



@Entity
@Table(name = "estado")
public class Estado implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String nome;
    private String sigla;

    // Getters e Setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSigla() {
        return sigla;
    }
    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public static long getSerialVersionUID(){
        return serialVersionUID;
    }
}


 */