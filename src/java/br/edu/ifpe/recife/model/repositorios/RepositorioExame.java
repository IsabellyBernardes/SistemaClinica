/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.edu.ifpe.recife.model.repositorios;

import br.edu.ifpe.recife.model.negocio.Exame;
import br.edu.ifpe.recife.model.negocio.ItemExame;
import java.util.ArrayList;
import java.util.List;

/**
 * 
 * @author isabe
 */
public class RepositorioExame {
    private static List<Exame> exames;

    static {
        exames = new ArrayList<>();
    }

    public static void criar(Exame e) {
        exames.add(e);

        if (e.getItensExame() != null) {
            for (ItemExame item : e.getItensExame()) {
                RepositorioItemExame.criar(item);
            }
        }
    }

    public static void atualizar(Exame e) {
        for (int i = 0; i < exames.size(); i++) {
            if (exames.get(i).getCodigo() == e.getCodigo()) {
                Exame eAux = exames.get(i);
                eAux.setObservacao(e.getObservacao());
                
                if (e.getItensExame() != null) {
                    for (ItemExame item : e.getItensExame()) {
                        RepositorioItemExame.atualizar(item);
                    }
                }
                return;
            }
        }
    }

    public static Exame ler(int codigo) {
        for (Exame e : exames) {
            if (e.getCodigo() == codigo) {
                return e;
            }
        }
        return null;
    }

    public static void deletar(Exame e) {
        exames.remove(e);

        if (e.getItensExame() != null) {
            for (ItemExame item : e.getItensExame()) {
                RepositorioItemExame.deletar(item);
            }
        }
    }

    public static List<Exame> lerTudo() {
        return exames;
    }
}
