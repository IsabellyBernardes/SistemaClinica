package br.edu.ifpe.recife.model.repositorios;

import br.edu.ifpe.recife.model.negocio.Medico;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author isabe
 */
public class RepositorioMedico {
    
    private static List<Medico> medicos;
    
    static {
        medicos = new ArrayList<>();
        
         medicos.add(new Medico("CRM12345", "Dra. Ana Costa", "Clínica Geral", "(81) 99345-6789", "senha123"));
        medicos.add(new Medico("CRM67890", "Dr. Carlos Brito", "Pediatria", "(81) 99678-9012", "senha456"));
    }
    
    public static void criar(Medico m) {
        medicos.add(m);
    }

    public static Medico login(String crm, String senha) {
        if (crm == null || senha == null) {
            return null;
        }
        for (Medico m : medicos) {
            if (m != null && m.getCrm() != null && m.getSenha() != null) {
                if (m.getCrm().equals(crm) && m.getSenha().equals(senha)) {
                    return m;
                }
            }
        }
        return null;
    }

    public static void atualizar(Medico m) {
        for (int i = 0; i < medicos.size(); i++) {
            if (medicos.get(i).getCrm().equals(m.getCrm())) {
                Medico mAux = medicos.get(i);
                mAux.setNome(m.getNome());
                mAux.setEspecialidade(m.getEspecialidade());
                mAux.setContato(m.getContato());
                mAux.setSenha(m.getSenha());
                return;
            }
        }
    }
    
    public static boolean alterarSenha(String crm, String senhaAtual, String novaSenha) {
        Medico m = ler(crm);
        if (m == null) return false;
        if (!m.getSenha().equals(senhaAtual)) return false;
        m.setSenha(novaSenha);
        return true;
    }

    public static Medico ler(String crm) {
        for (Medico m : medicos) {
            if (m.getCrm().equals(crm)) {
                return m;
            }
        }
        return null;
    }

    public static void deletar(Medico m) {
        medicos.remove(m);
    }

    public static List<Medico> lerTudo() {
        return medicos;
    }
    
}