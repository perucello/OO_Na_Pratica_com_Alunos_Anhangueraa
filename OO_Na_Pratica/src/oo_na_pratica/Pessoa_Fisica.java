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
public class Pessoa_Fisica extends Pessoa{
    
    String cpf;

    public Pessoa_Fisica() {
    }

    public Pessoa_Fisica(String cpf) {
        this.cpf = cpf;
    }

    public Pessoa_Fisica(String cpf, String nome) {
        super(nome);
        this.cpf = cpf;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    
    
    
}
