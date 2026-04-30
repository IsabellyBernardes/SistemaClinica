/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.edu.ifpe.recife.model.repositorios;

import br.edu.ifpe.recife.model.negocio.Paciente;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author isabe
 */
public class RepositorioPaciente {

    private static List<Paciente> pacientes;

    static {
        RepositorioPaciente.pacientes = new ArrayList<>();
        
        pacientes.add(new Paciente("11122233344", "Maria Silva", "Rua das Flores, 100", "(81) 99123-4567", "Unimed"));
        pacientes.add(new Paciente("55566677788", "João Oliveira", "Av. Principal, 250", "(81) 99876-5432", "Bradesco Saúde"));

    }

    public static void cadastrar(Paciente p) {
        pacientes.add(p);
    }

    public static void atualizar(Paciente p) {
        for (int i = 0; i < pacientes.size(); i++) {
            if (pacientes.get(i).getCpf().equals(p.getCpf())) {
                Paciente pAux = pacientes.get(i);
                pAux.setNome(p.getNome());
                pAux.setEndereco(p.getEndereco());
                pAux.setContato(p.getContato());
                pAux.setPlanoSaude(p.getPlanoSaude());
                return;
            }
        }
    }

    public static Paciente ler(String cpf) {
        for (Paciente pAux : pacientes) {
            if (pAux.getCpf().equals(cpf)) {
                return pAux;
            }
        }
        return null;
    }

    public static void deletar(Paciente p) {
        pacientes.remove(p);
    }

    public static List<Paciente> lerTudo() {
        return pacientes;
    }
}

