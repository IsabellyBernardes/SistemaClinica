/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.edu.ifpe.recife.model.repositorios;

import br.edu.ifpe.recife.model.negocio.ItemReceituario;
import br.edu.ifpe.recife.model.negocio.Medicamento;
import java.util.ArrayList;
import java.util.List;

/**
 * 
 * @author isabe
 */
public class RepositorioItemReceituario {
    private static List<ItemReceituario> itensReceituario;

    static {
        itensReceituario = new ArrayList<>();
    }

    public static void criar(ItemReceituario ir) {
        itensReceituario.add(ir);
    }

    public static void atualizar(ItemReceituario ir) {
        for (int i = 0; i < itensReceituario.size(); i++) {
            if (itensReceituario.get(i).getCodigo() == ir.getCodigo()) {
                ItemReceituario irAux = itensReceituario.get(i);
                irAux.setDosagem(ir.getDosagem());
                irAux.setIntervaloEntreDoses(ir.getIntervaloEntreDoses());
                irAux.setObservacao(ir.getObservacao());
                irAux.setMedicamento(ir.getMedicamento()); 
                return;
            }
        }
    }

    public static ItemReceituario ler(int codigo) {
        for (ItemReceituario ir : itensReceituario) {
            if (ir.getCodigo() == codigo) {
                return ir;
            }
        }
        return null;
    }

    public static void deletar(ItemReceituario ir) {
        itensReceituario.remove(ir);
    }

    public static List<ItemReceituario> lerTudo() {
        return itensReceituario;
    }

    public static List<ItemReceituario> lerItensPorReceituario(int codigoReceituario) {
        List<ItemReceituario> itensDoReceituario = new ArrayList<>();
        return itensDoReceituario;
    }
}
