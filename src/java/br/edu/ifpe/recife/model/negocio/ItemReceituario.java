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
public class ItemReceituario {
    private int codigo;
    private int dosagem;
    private int intervaloEntreDoses;
    private String observacao;
    
    private Medicamento medicamento;
    
    public ItemReceituario (int codigo, int dosagem, int intervaloEntreDoses, String observacao, Medicamento medicamento){
        this.codigo=codigo;
        this.dosagem=dosagem;
        this.intervaloEntreDoses=intervaloEntreDoses;
        this.observacao=observacao;
        this.medicamento = medicamento;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public int getDosagem() {
        return dosagem;
    }

    public void setDosagem(int dosagem) {
        this.dosagem = dosagem;
    }

    public int getIntervaloEntreDoses() {
        return intervaloEntreDoses;
    }

    public void setIntervaloEntreDoses(int intervaloEntreDoses) {
        this.intervaloEntreDoses = intervaloEntreDoses;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public Medicamento getMedicamento() {
        return medicamento;
    }

    public void setMedicamento(Medicamento medicamento) {
        this.medicamento = medicamento;
    }
    
    
}
