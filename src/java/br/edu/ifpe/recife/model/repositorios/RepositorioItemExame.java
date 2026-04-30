/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.edu.ifpe.recife.model.repositorios;

import br.edu.ifpe.recife.model.negocio.ItemExame;
import br.edu.ifpe.recife.model.negocio.IndicadorExame;
import java.util.ArrayList;
import java.util.List;

/**
 * 
 * @author isabe
 */
public class RepositorioItemExame {
    private static List<ItemExame> itensExame;

    static {
        itensExame = new ArrayList<>();
    }

    public static void criar(ItemExame ie) {
        itensExame.add(ie);
    }

    public static void atualizar(ItemExame ie) {
        for (int i = 0; i < itensExame.size(); i++) {
            if (itensExame.get(i).getCodigo() == ie.getCodigo()) {
                ItemExame ieAux = itensExame.get(i);
                ieAux.setValorIndicador(ie.getValorIndicador());
                ieAux.setObservacao(ie.getObservacao());
                ieAux.setIndicadorExame(ie.getIndicadorExame()); 
                return;
            }
        }
    }

    public static ItemExame ler(int codigo) {
        for (ItemExame ie : itensExame) {
            if (ie.getCodigo() == codigo) {
                return ie;
            }
        }
        return null;
    }

    public static void deletar(ItemExame ie) {
        itensExame.remove(ie);
    }

    public static List<ItemExame> lerTudo() {
        return itensExame;
    }

    public static List<ItemExame> lerItensPorExame(int codigoExame) {
        List<ItemExame> itensDoExame = new ArrayList<>();
        return itensDoExame;
    }
}
