/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package oo_na_pratica;

/**
 *
 * @author HOME
 */
public class Pessoa_Juridica extends Pessoa{
    
    String cnpj;

    public Pessoa_Juridica() {
    }

    public Pessoa_Juridica(String cnpj) {
        this.cnpj = cnpj;
    }

    public Pessoa_Juridica(String cnpj, String nome) {
        super(nome);
        this.cnpj = cnpj;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    
    
}
