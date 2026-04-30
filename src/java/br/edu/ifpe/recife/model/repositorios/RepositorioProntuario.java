/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.edu.ifpe.recife.model.repositorios;

import br.edu.ifpe.recife.model.negocio.Prontuario;
import br.edu.ifpe.recife.model.negocio.Receituario;
import br.edu.ifpe.recife.model.negocio.Exame;
import java.util.ArrayList;
import java.util.List;

/**
 * cuidado
 * @author isabe
 */
public class RepositorioProntuario {
    private static List<Prontuario> prontuarios;

    static {
        prontuarios = new ArrayList<>();
    }

    public static void criar(Prontuario p) {
        prontuarios.add(p);
    }
    public static Prontuario ler(String descricao) {
        for (Prontuario p : prontuarios) {
            if (p.getDescricao().equals(descricao)) {
                return p;
            }
        }
        return null;
    }

    public static void atualizar(Prontuario p) {
        for (int i = 0; i < prontuarios.size(); i++) {
            if (prontuarios.get(i).getDescricao().equals(p.getDescricao())) {
                Prontuario pAux = prontuarios.get(i);
                pAux.setObservacao(p.getObservacao());
                return;
            }
        }
    }

    public static void deletar(Prontuario p) {
        prontuarios.remove(p);
    }

    public static List<Prontuario> lerTudo() {
        return prontuarios;
    }
}
