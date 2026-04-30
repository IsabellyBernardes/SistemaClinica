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
public class Exame {
    private int codigo;
    private String observacao;

    private List<ItemExame> itensExame;

    public Exame() {
        this.itensExame = new ArrayList<>(); 
    }

    public Exame(int codigo, String observacao) {
        this.codigo = codigo;
        this.observacao = observacao;
        this.itensExame = new ArrayList<>(); 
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

    public List<ItemExame> getItensExame() {
        return itensExame;
    }

    public void setItensExame(List<ItemExame> itensExame) {
        this.itensExame = itensExame;
    }
}
