/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.edu.ifpe.recife.model.repositorios;

import br.edu.ifpe.recife.model.negocio.Receituario;
import br.edu.ifpe.recife.model.negocio.ItemReceituario;
import java.util.ArrayList;
import java.util.List;

/**
 * 
 * @author isabe
 */
public class RepositorioReceituario {
    private static List<Receituario> receituarios;

    static {
        receituarios = new ArrayList<>();
    }

    public static void criar(Receituario r) {
        receituarios.add(r);
       
        if (r.getItensReceituario() != null) {
            for (ItemReceituario item : r.getItensReceituario()) {
                RepositorioItemReceituario.criar(item); 
            }
        }
    }

    public static void atualizar(Receituario r) {
        for (int i = 0; i < receituarios.size(); i++) {
            if (receituarios.get(i).getCodigo() == r.getCodigo()) {
                Receituario rAux = receituarios.get(i);
                rAux.setObservacao(r.getObservacao());
               
                if (r.getItensReceituario() != null) {
                    for (ItemReceituario item : r.getItensReceituario()) {
                        RepositorioItemReceituario.atualizar(item);
                    }
                }
                return;
            }
        }
    }

    public static Receituario ler(int codigo) {
        for (Receituario r : receituarios) {
            if (r.getCodigo() == codigo) {
                return r;
            }
        }
        return null;
    }

    public static void deletar(Receituario r) {
        receituarios.remove(r);
        if (r.getItensReceituario() != null) {
            for (ItemReceituario item : r.getItensReceituario()) {
                RepositorioItemReceituario.deletar(item);
            }
        }
    }

    public static List<Receituario> lerTudo() {
        return receituarios;
    }
}
