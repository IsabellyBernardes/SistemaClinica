/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.edu.ifpe.recife.model.negocio;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author isabe
 */
public class Receituario {
    private int codigo;
    private String observacao;
    
    private List<ItemReceituario> itensReceituario;
    
    public Receituario() {
        this.itensReceituario = new ArrayList<>();
    }

    public Receituario(int codigo, String observacao) {
        this.codigo = codigo;
        this.observacao = observacao;
        this.itensReceituario = new ArrayList<>();
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public List<ItemReceituario> getItensReceituario() {
        return itensReceituario;
    }

    public void setItensReceituario(List<ItemReceituario> itensReceituario) {
        this.itensReceituario = itensReceituario;
    }
    
    
}
