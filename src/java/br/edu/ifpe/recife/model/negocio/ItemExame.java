/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.edu.ifpe.recife.model.negocio;

/**
 *
 * @author isabe
 */
public class ItemExame {
    private int codigo;
    private String valorIndicador;
    private String observacao;
    
    private IndicadorExame indicadorExame;
    
    public ItemExame (int codigo, String valorIndicador, String observacao, IndicadorExame indicadorExame){
        this.codigo=codigo;
        this.valorIndicador=valorIndicador;
        this.observacao=observacao;
        this.indicadorExame = indicadorExame;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getValorIndicador() {
        return valorIndicador;
    }

    public void setValorIndicador(String valorIndicador) {
        this.valorIndicador = valorIndicador;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public IndicadorExame getIndicadorExame() {
        return indicadorExame;
    }

    public void setIndicadorExame(IndicadorExame indicadorExame) {
        this.indicadorExame = indicadorExame;
    }
    
    
}
