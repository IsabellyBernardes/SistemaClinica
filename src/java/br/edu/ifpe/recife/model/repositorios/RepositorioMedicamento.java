/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.edu.ifpe.recife.model.repositorios;

import br.edu.ifpe.recife.model.negocio.Medicamento;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author isabe
 */
public class RepositorioMedicamento {
    
    private static List<Medicamento> medicamentos;
    
    static{
        medicamentos = new ArrayList<>();
        
        medicamentos.add(new Medicamento(101, "Paracetamol", 500, "mg", "Analgésico e antipirético.", "Tomar a cada 6 horas."));
        medicamentos.add(new Medicamento(102, "Amoxicilina", 250, "mg", "Antibiótico.", "Tomar a cada 8 horas."));
        medicamentos.add(new Medicamento(103, "Ibuprofeno", 400, "mg", "Anti-inflamatório.", "Tomar a cada 8 horas com alimentos."));
        medicamentos.add(new Medicamento(104, "Dipirona", 500, "mg", "Analgésico e antipirético.", "Tomar a cada 6 horas."));
        medicamentos.add(new Medicamento(105, "Omeprazol", 20, "mg", "Inibidor de bomba de prótons.", "Tomar 30 minutos antes do café da manhã."));
    }
    
    public static void criar(Medicamento m){
        medicamentos.add(m);
    }
    
    public static void atualizar(Medicamento m) {
        for (int i = 0; i < medicamentos.size(); i++) {
            if (medicamentos.get(i).getCodigo() == m.getCodigo()) {
                Medicamento mAux = medicamentos.get(i);
                mAux.setNome(m.getNome());
                mAux.setDosagem(m.getDosagem());
                mAux.setTipoDosagem(m.getTipoDosagem());
                mAux.setDescricao(m.getDescricao());
                mAux.setObservacao(m.getObservacao());
                return;
            }
        }
    }

    public static Medicamento ler(int codigo) {
        for (Medicamento m : medicamentos) {
            if (m.getCodigo() == codigo) {
                return m;
            }
        }
        return null;
    }

    public static void deletar(Medicamento m) {
        medicamentos.remove(m);
    }

    public static List<Medicamento> lerTudo() {
        return medicamentos;
    }
    
}
