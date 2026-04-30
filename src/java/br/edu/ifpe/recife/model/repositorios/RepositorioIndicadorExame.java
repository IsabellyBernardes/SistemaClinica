/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.edu.ifpe.recife.model.repositorios;

import br.edu.ifpe.recife.model.negocio.IndicadorExame;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author isabe
 */
public class RepositorioIndicadorExame {
    
    private static List<IndicadorExame> indicadores;

    static {
        indicadores = new ArrayList<>();
        
         indicadores.add(new IndicadorExame(201, "Glicose", "Nível de açúcar no sangue.", 70.0, 99.0));
        indicadores.add(new IndicadorExame(202, "Colesterol Total", "Nível total de colesterol.", 0.0, 200.0));
        indicadores.add(new IndicadorExame(203, "Pressão Arterial", "Medida da pressão sanguínea.", 90.0, 120.0));
        indicadores.add(new IndicadorExame(204, "Hemoglobina", "Nível de hemoglobina no sangue.", 12.0, 16.0));
        indicadores.add(new IndicadorExame(205, "Creatinina", "Nível de creatinina no sangue (função renal).", 0.6, 1.3));
    }

    public static void criar(IndicadorExame i) {
        indicadores.add(i);
    }

    public static void atualizar(IndicadorExame i) {
        for (int index = 0; index < indicadores.size(); index++) {
            if (indicadores.get(index).getCodigo() == i.getCodigo()) {
                IndicadorExame iAux = indicadores.get(index);
                iAux.setIndicador(i.getIndicador());
                iAux.setDescricao(i.getDescricao());
                iAux.setMinValorReferencia(i.getMinValorReferencia());
                iAux.setMaxValorReferencia(i.getMaxValorReferencia());
                return;
            }
        }
    }

    public static IndicadorExame ler(int codigo) {
        for (IndicadorExame i : indicadores) {
            if (i.getCodigo() == codigo) {
                return i;
            }
        }
        return null;
    }

    public static void deletar(IndicadorExame i) {
        indicadores.remove(i);
    }

    public static List<IndicadorExame> lerTudo() {
        return indicadores;
    }
    
}
