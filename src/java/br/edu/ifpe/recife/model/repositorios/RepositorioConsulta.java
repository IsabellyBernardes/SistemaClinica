/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.edu.ifpe.recife.model.repositorios;

import br.edu.ifpe.recife.model.negocio.Consulta;
import br.edu.ifpe.recife.model.negocio.Paciente;
import br.edu.ifpe.recife.model.negocio.Medico;
import br.edu.ifpe.recife.model.negocio.Prontuario;
import br.edu.ifpe.recife.model.repositorios.RepositorioProntuario;
import java.util.ArrayList;
import java.util.List;

/**
 * 
 * @author isabe
 */
public class RepositorioConsulta {
    private static List<Consulta> consultas;

    static {
        consultas = new ArrayList<>();
        
    }

    public static void criar(Consulta c) {
        consultas.add(c); 
         if (c.getProntuario() != null) {
            RepositorioProntuario.criar(c.getProntuario()); 
            
        }
    }

    public static void atualizar(Consulta c) {
        for (int i = 0; i < consultas.size(); i++) {
            if (consultas.get(i).getCodigo() == c.getCodigo()) {
                Consulta cAux = consultas.get(i);
                cAux.setPaciente(c.getPaciente()); 
                cAux.setMedico(c.getMedico());     
                cAux.setDataHora(c.getDataHora());
                cAux.setDataHoraVolta(c.getDataHoraVolta());
                cAux.setObservacao(c.getObservacao());
                cAux.setProntuario(c.getProntuario()); 
                
                
                if (c.getProntuario() != null) {
                    RepositorioProntuario.atualizar(c.getProntuario());
                }
                return;
            }
        }
    }

    public static Consulta ler(int codigo) {
        for (Consulta c : consultas) {
            if (c.getCodigo() == codigo) {
                return c;
            }
        }
        return null;
    }

     public static void deletar(int codigo) { 
        Consulta consultaParaRemover = null;
        Prontuario prontuarioParaRemover = null; 

        for (Consulta c : consultas) {
            if (c.getCodigo() == codigo) {
                consultaParaRemover = c;
                prontuarioParaRemover = c.getProntuario(); 
                break;
            }
        }

        if (consultaParaRemover != null) {
            consultas.remove(consultaParaRemover);
            
            if (prontuarioParaRemover != null) {
                RepositorioProntuario.deletar(prontuarioParaRemover); 
                
            }
        } else {

        }
    }

    public static List<Consulta> lerTudo() {
        
        return new ArrayList<>(consultas); 
    }
}
