package br.edu.ifpe.model.controllers;

import br.edu.ifpe.recife.model.negocio.Consulta;
import br.edu.ifpe.recife.model.negocio.Medico;
import br.edu.ifpe.recife.model.repositorios.RepositorioConsulta;
import br.edu.ifpe.recife.model.repositorios.RepositorioMedico;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author isabe
 */
@WebServlet(name = "Medicos", urlPatterns = {"/Medicos"})
public class Medicos extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String op = request.getParameter("op");

        if (op == null) {
            op = "listar";
        }

        switch (op) {
            case "exibirLogin": {
                getServletContext().getRequestDispatcher("/loginMedico.jsp").forward(request, response);
                break;
            }
            case "listar": {
                List<Medico> medicos = RepositorioMedico.lerTudo();
                request.setAttribute("listaMedicos", medicos);
                getServletContext().getRequestDispatcher("/medicos/listaMedicos.jsp").forward(request, response);
                break;
            }
            case "exibirCadastro": {
                getServletContext().getRequestDispatcher("/medicos/cadastroMedico.jsp").forward(request, response);
                break;
            }
            case "exibirAlteracao": {
                String crm = request.getParameter("crm");
                if (crm != null && !crm.isEmpty()) {
                    Medico m = RepositorioMedico.ler(crm);
                    request.setAttribute("medicoParaAlterar", m);
                    getServletContext().getRequestDispatcher("/medicos/alterarMedico.jsp").forward(request, response);
                } else {
                    request.getSession().setAttribute("msg", "Erro: CRM não fornecido para alteração.");
                    response.sendRedirect("Medicos?op=listar");
                }
                break;
            }
            case "exibirPerfil": {
                Medico medicoLogado = (Medico) request.getSession().getAttribute("medicoLogado");
                if (medicoLogado != null) {
                    request.setAttribute("medico", medicoLogado);
                    getServletContext().getRequestDispatcher("/medicos/alterarPerfil.jsp").forward(request, response);
                } else {
                    request.getSession().setAttribute("msg", "Você não está logado.");
                    response.sendRedirect("loginMedico.jsp");
                }
                break;
            }
            case "exibirAlterarSenha": {
                getServletContext().getRequestDispatcher("/medicos/alterarSenha.jsp").forward(request, response);
                break;
            }
            case "logout": { 
                request.getSession().invalidate();
                response.sendRedirect("loginMedico.jsp"); 
                break;
            }

            default: {
                request.getSession().setAttribute("msg", "Operação GET inválida.");
                response.sendRedirect("Medicos?op=listar");
                break;
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String op = request.getParameter("op");

        if (op == null) {
            request.getSession().setAttribute("msg", "Operação POST não especificada.");
            response.sendRedirect("Medicos?op=listar");
            return;
        }

        switch (op) {
            case "login": {
                String crm = request.getParameter("crm");
                String senhaDigitadaLogin = request.getParameter("senha");

                Medico m = RepositorioMedico.login(crm, senhaDigitadaLogin); 

                if (m == null) {
                    request.getSession().setAttribute("msg", "CRM ou senha inválidos!");
                    response.sendRedirect("loginMedico.jsp");
                    return; 
                } else { 
                    request.getSession().setAttribute("medicoLogado", m);
                    List<Consulta> consultasDoMedico = new java.util.ArrayList<>();
                    List<Consulta> todasConsultas = RepositorioConsulta.lerTudo(); 
                    for (Consulta cons : todasConsultas) {
                        
                        if (cons.getMedico() != null && cons.getMedico().getCrm().equals(m.getCrm())) {
                            consultasDoMedico.add(cons);
                        }
                    }
                    request.setAttribute("consultasDoMedico", consultasDoMedico);
                    response.sendRedirect("indexMedico.jsp");
                    return; 
                }
            }
            case "cadastrar": {
                String crm = request.getParameter("crm");
                String nome = request.getParameter("nome");
                String especialidade = request.getParameter("especialidade");
                String contato = request.getParameter("contato");
                String senha = request.getParameter("senha"); 


                if (crm == null || crm.isEmpty() || nome == null || nome.isEmpty() || senha == null || senha.isEmpty()) {
                    request.getSession().setAttribute("msg", "Erro: CRM, nome e senha são obrigatórios para cadastro.");
                    response.sendRedirect("Medicos?op=exibirCadastro");
                    return;
                }

                Medico m = new Medico(crm, nome, especialidade, contato, senha.trim());
 
                if (RepositorioMedico.ler(crm) != null) {
                    request.getSession().setAttribute("msg", "Erro: Médico com CRM " + crm + " já cadastrado!");
                    response.sendRedirect("Medicos?op=exibirCadastro");
                    return;
                }

                RepositorioMedico.criar(m);
                request.getSession().setAttribute("msg", "Médico " + nome + " cadastrado com sucesso! Faça seu login.");
                response.sendRedirect("loginMedico.jsp");
                break;
            }
            case "atualizar": {
                String crm = request.getParameter("crm");
                String nome = request.getParameter("nome");
                String especialidade = request.getParameter("especialidade");
                String contato = request.getParameter("contato");
 
                Medico medicoExistente = RepositorioMedico.ler(crm);
                if (medicoExistente == null) {
                    request.getSession().setAttribute("msg", "Erro: Médico com CRM " + crm + " não encontrado para atualização.");
                    response.sendRedirect("Medicos?op=listar");
                    return;
                }

                Medico mAtualizado = new Medico(crm, nome, especialidade, contato, medicoExistente.getSenha());
                RepositorioMedico.atualizar(mAtualizado);
                request.getSession().setAttribute("msg", "Médico " + nome + " atualizado com sucesso!");
                response.sendRedirect("Medicos?op=listar");
                break;
            }
            case "alterarPerfil": {
                String crmDoForm = request.getParameter("crm"); 
                String nome = request.getParameter("nome");
                String especialidade = request.getParameter("especialidade");
                String contato = request.getParameter("contato");
                String senhaAtualForm = request.getParameter("senhaAtual"); 

                Medico medicoLogadoNaSessao = (Medico) request.getSession().getAttribute("medicoLogado");
                
                System.out.println("DEBUG ALTERAR PERFIL POST: medicoLogadoNaSessao é null? " + (medicoLogadoNaSessao == null));
                if (medicoLogadoNaSessao != null) {
                    System.out.println("DEBUG ALTERAR PERFIL POST: CRM da sessão: [" + medicoLogadoNaSessao.getCrm() + "]");
                    System.out.println("DEBUG ALTERAR PERFIL POST: CRM da sessão == CRM do form? " + medicoLogadoNaSessao.getCrm().equals(crmDoForm));
                }

                if (medicoLogadoNaSessao == null || crmDoForm == null || crmDoForm.isEmpty() || !medicoLogadoNaSessao.getCrm().equals(crmDoForm)) {

                    if (medicoLogadoNaSessao == null) System.out.println("  - Motivo: medicoLogadoNaSessao é null.");
                    if (crmDoForm == null || crmDoForm.isEmpty()) System.out.println("  - Motivo: crmDoForm é null ou vazio.");
                    if (medicoLogadoNaSessao != null && !medicoLogadoNaSessao.getCrm().equals(crmDoForm)) System.out.println("  - Motivo: CRMs não batem. Sessão: [" + medicoLogadoNaSessao.getCrm() + "] vs Form: [" + crmDoForm + "]");

                    request.getSession().setAttribute("msg", "Erro: Sessão inválida ou dados do perfil inconsistentes. Faça login novamente.");
                    response.sendRedirect("loginMedico.jsp");
                    return;
                }

                Medico medicoNoRepositorio = RepositorioMedico.ler(crmDoForm); // Busca do "BD"
                
                System.out.println("DEBUG ALTERAR PERFIL POST: Medico NO REPOSITORIO (para validação). CRM: " + (medicoNoRepositorio != null ? medicoNoRepositorio.getCrm() : "NULL"));
                System.out.println("DEBUG ALTERAR PERFIL POST: Senha ARMAZENADA (repositorio): [" + (medicoNoRepositorio != null ? medicoNoRepositorio.getSenha() : "NULL") + "]");

                if (medicoNoRepositorio == null) {
                    request.getSession().setAttribute("msg", "Erro: Seu perfil não foi encontrado na base de dados (após validação de sessão). Faça login novamente.");
                    response.sendRedirect("loginMedico.jsp");
                    return;
                }

                if (!medicoNoRepositorio.getSenha().trim().equals(senhaAtualForm.trim())) {
                    request.getSession().setAttribute("msg", "Erro: Senha atual incorreta. As alterações não foram salvas.");
                    response.sendRedirect("Medicos?op=exibirPerfil");
                    return;
                } else {
                    
                }


                Medico mAlterado = new Medico(crmDoForm, nome, especialidade, contato, medicoNoRepositorio.getSenha()); // Usar a senha DO REPOSITÓRIO

                RepositorioMedico.atualizar(mAlterado);

                request.getSession().setAttribute("medicoLogado", mAlterado);

                request.getSession().setAttribute("msg", "Seu perfil foi alterado com sucesso!");
                response.sendRedirect("indexMedico.jsp");
                break; 
            } 
            case "alterarSenha": {
                String crm = request.getParameter("crm"); 
                String senhaAtual = request.getParameter("senhaAtual");
                String novaSenha = request.getParameter("novaSenha");
                String confirmaNovaSenha = request.getParameter("confirmaNovaSenha");

                Medico medicoLogadoNaSessao = (Medico) request.getSession().getAttribute("medicoLogado");

                Medico medicoNoRepositorio = RepositorioMedico.ler(crm); 

                if (medicoNoRepositorio == null || medicoLogadoNaSessao == null || !medicoNoRepositorio.getCrm().equals(medicoLogadoNaSessao.getCrm())) {

                    if (medicoNoRepositorio == null) System.out.println("  - Causa: medicoNoRepositorio é null.");
                    if (medicoLogadoNaSessao == null) System.out.println("  - Causa: medicoLogadoNaSessao é null.");
                    if (medicoNoRepositorio != null && medicoLogadoNaSessao != null && !medicoNoRepositorio.getCrm().equals(medicoLogadoNaSessao.getCrm())) System.out.println("  - Causa: CRMs não batem.");

                    request.getSession().setAttribute("msg", "Erro de sessão ou CRM inválido. Faça login novamente.");
                    response.sendRedirect("loginMedico.jsp");
                    return;
                }

                if (!novaSenha.trim().equals(confirmaNovaSenha.trim())) { 
                    request.getSession().setAttribute("msg", "Erro: A nova senha e a confirmação não são iguais!");
                    response.sendRedirect("Medicos?op=exibirAlterarSenha");
                    return;
                }

                if (RepositorioMedico.alterarSenha(medicoNoRepositorio.getCrm(), senhaAtual.trim(), novaSenha.trim())) {
                    request.getSession().setAttribute("medicoLogado", RepositorioMedico.ler(medicoNoRepositorio.getCrm()));
                    request.getSession().setAttribute("msg", "Senha alterada com sucesso!");
                    response.sendRedirect("indexMedico.jsp");
                } else {
                    request.getSession().setAttribute("msg", "Erro: A senha atual está incorreta!");
                    response.sendRedirect("Medicos?op=exibirAlterarSenha");
                }
                break;
            }
            case "excluir": {
                String crm = request.getParameter("crm");

                if (crm == null || crm.isEmpty()) {
                    request.getSession().setAttribute("msg", "Erro: CRM não fornecido para deleção.");
                    response.sendRedirect("Medicos?op=listar");
                    return;
                }
                Medico medicoParaDeletar = RepositorioMedico.ler(crm);
                if (medicoParaDeletar != null) {
                    RepositorioMedico.deletar(medicoParaDeletar);
                    request.getSession().setAttribute("msg", "Médico com CRM " + crm + " deletado com sucesso!");
                } else {
                    request.getSession().setAttribute("msg", "Erro: Médico com CRM " + crm + " não encontrado para deleção.");
                }
                response.sendRedirect("Medicos?op=listar");
                break;
            }
            default: {
                request.getSession().setAttribute("msg", "Operação POST inválida.");
                response.sendRedirect("Medicos?op=listar");
                break;
            }
        }
    }

    @Override
    public String getServletInfo() {
        return "Controlador de médicos";
    }
}