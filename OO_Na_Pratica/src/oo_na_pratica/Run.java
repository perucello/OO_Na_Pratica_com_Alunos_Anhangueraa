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
public class Run {

    public static void main(String[] args) {
        
        
        // teste pessoa
        Pessoa p = new Pessoa();
        p.setNome("Fabio");
        System.out.println("Nome da Pessoa: " + p.getNome());
        System.out.println("*******************************");
        
        // Pessoa Fisica
        Pessoa_Fisica pf = new Pessoa_Fisica();
        pf.setNome("Fabio");
        pf.setCpf("00.000.000-00");
        System.out.println("Nome Pessoa Fisica: " + pf.getNome());
        System.out.println("CPF: " + pf.getCpf());
        System.out.println("*******************************");
        
        // Pessoa Juridica
        Pessoa_Juridica pj = new Pessoa_Juridica();
        pj.setNome("EducaCiencia FastCode");
        pj.setCnpj("00.000.000/0001-00");
        System.out.println("Pessoa Juridica: " + pj.getNome());
        System.out.println("CNPJ: " + pj.getCnpj());
        System.out.println("*******************************");
        
        // acao da Pessoa - interfacec
        Pessoa_Acao pa = new Pessoa_Acao();
        pa.setAcao("caminhar");
        System.out.println("Pessoa esta pensando em " + pa.getAcao());
        pa.andar();
        
        
        
        
    }
}
