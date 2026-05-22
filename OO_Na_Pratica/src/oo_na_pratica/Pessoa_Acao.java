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
public class Pessoa_Acao implements Acao_da_Pessoa{
    
    String acao;

    public Pessoa_Acao() {
    }

    public Pessoa_Acao(String acao) {
        this.acao = acao;
    }

    public String getAcao() {
        return acao;
    }

    public void setAcao(String acao) {
        this.acao = acao;
    }

    // contrato do Implements (interface)
    @Override
    public void andar() {
        //throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
        System.out.println("andando...");
    }
    
    

    
}
