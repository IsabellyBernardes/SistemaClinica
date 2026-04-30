package br.edu.ifpe.model.controllers;

import br.edu.ifpe.recife.model.negocio.Consulta;
import br.edu.ifpe.recife.model.negocio.Medico;
import br.edu.ifpe.recife.model.negocio.Paciente;
import br.edu.ifpe.recife.model.negocio.Prontuario; 
import br.edu.ifpe.recife.model.repositorios.RepositorioConsulta;
import br.edu.ifpe.recife.model.repositorios.RepositorioMedico; 
import br.edu.ifpe.recife.model.repositorios.RepositorioPaciente; 
import br.edu.ifpe.recife.model.repositorios.RepositorioProntuario; 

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
@WebServlet(name = "Consultas", urlPatterns = {"/Consultas"})
public class Consultas extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String op = request.getParameter("op");

        if (op == null) {
            op = "listar"; 
        }

        switch (op) {
            case "listar": {
                List<Consulta> consultas = RepositorioConsulta.lerTudo();
                request.setAttribute("listaConsultas", consultas);
                getServletContext().getRequestDispatcher("/listaConsultas.jsp").forward(request, response);
                break;
            }
            case "exibirCadastro": { 
                List<Paciente> pacientes = RepositorioPaciente.lerTudo();
                List<Medico> medicos = RepositorioMedico.lerTudo();

                System.out.println("DEBUG CONSULTAS CONTROLLER - exibirCadastro:");
                System.out.println("  Tamanho da listaPacientes: " + (pacientes != null ? pacientes.size() : "null"));
                System.out.println("  Tamanho da listaMedicos: " + (medicos != null ? medicos.size() : "null"));
                
                request.setAttribute("listaPacientes", pacientes);
                request.setAttribute("listaMedicos", medicos);
                request.setAttribute("acaoFormulario", "cadastrar");
                getServletContext().getRequestDispatcher("/formConsulta.jsp").forward(request, response);
                break;
            }
            case "exibirAlteracao": { 
                String codigoStr = request.getParameter("codigo");
                if (codigoStr != null && !codigoStr.isEmpty()) {
                    try {
                        int codigo = Integer.parseInt(codigoStr);
                        Consulta c = RepositorioConsulta.ler(codigo);

                        if (c == null) {
                            request.getSession().setAttribute("msg", "Erro: Consulta com código " + codigo + " não encontrada.");
                            response.sendRedirect("Consultas?op=listar");
                            return;
                        }

                        List<Paciente> pacientes = RepositorioPaciente.lerTudo();
                        List<Medico> medicos = RepositorioMedico.lerTudo();

                        System.out.println("DEBUG CONSULTAS CONTROLLER - exibirAlteracao:");
                        System.out.println("  Tamanho da listaPacientes: " + (pacientes != null ? pacientes.size() : "null"));
                        System.out.println("  Tamanho da listaMedicos: " + (medicos != null ? medicos.size() : "null"));

                        request.setAttribute("listaPacientes", pacientes);
                        request.setAttribute("listaMedicos", medicos);
                        request.setAttribute("consultaEmEdicao", c); 
                        request.setAttribute("acaoFormulario", "atualizar");
                        getServletContext().getRequestDispatcher("/formConsulta.jsp").forward(request, response);

                    } catch (NumberFormatException e) {
                        request.getSession().setAttribute("msg", "Erro: Código de consulta inválido.");
                        response.sendRedirect("Consultas?op=listar");
                    }
                } else {
                    request.getSession().setAttribute("msg", "Erro: Código não fornecido para alteração.");
                    response.sendRedirect("Consultas?op=listar");
                }
                break;
            }
            case "iniciarAtendimento": { 
                String codigoStr = request.getParameter("codigo");
                if (codigoStr == null || codigoStr.isEmpty()) {
                    request.getSession().setAttribute("msg", "Erro: Código da consulta não fornecido para iniciar atendimento.");
                    response.sendRedirect("Medicos?op=exibirLogin"); 
                    return;
                }
                
                try {
                    int codigoConsulta = Integer.parseInt(codigoStr);
                    Consulta consulta = RepositorioConsulta.ler(codigoConsulta);
                    
                    if (consulta == null) {
                        request.getSession().setAttribute("msg", "Erro: Consulta com código " + codigoConsulta + " não encontrada para atendimento.");
                        response.sendRedirect("Medicos?op=exibirLogin"); 
                        return;
                    }

                    Medico medicoLogado = (Medico) request.getSession().getAttribute("medicoLogado");
                    if (medicoLogado == null || !medicoLogado.getCrm().equals(consulta.getMedico().getCrm())) {
                        request.getSession().setAttribute("msg", "Erro: Você não tem permissão para iniciar atendimento nesta consulta ou não está logado.");
                        response.sendRedirect("Medicos?op=exibirLogin"); 
                        return;
                    }

                    request.setAttribute("consultaAtual", consulta);
                    request.setAttribute("pacienteAtual", consulta.getPaciente());
                    request.setAttribute("medicoAtual", consulta.getMedico());
                    request.setAttribute("prontuarioAtual", consulta.getProntuario());

                    request.setAttribute("listaMedicamentos", br.edu.ifpe.recife.model.repositorios.RepositorioMedicamento.lerTudo());
                    request.setAttribute("listaIndicadoresExame", br.edu.ifpe.recife.model.repositorios.RepositorioIndicadorExame.lerTudo());

                    getServletContext().getRequestDispatcher("/atendimentoConsulta.jsp").forward(request, response);
                    return;
                    
                } catch (NumberFormatException e) {
                    request.getSession().setAttribute("msg", "Erro: Código da consulta inválido.");
                    response.sendRedirect("Medicos?op=exibirLogin");
                    return;
                }
            }
            default: {
                request.getSession().setAttribute("msg", "Operação GET inválida.");
                response.sendRedirect("Consultas?op=listar");
                break;
            }
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    String op = request.getParameter("op");

    if (op == null) {
        request.getSession().setAttribute("msg", "Operação POST não especificada.");
        response.sendRedirect("home"); 
        return;
    }

    int codigo = 0;
    long pacienteCpf = 0;
    String medicoCrm = null;
    String dataHora = request.getParameter("dataHora");
    String dataHoraVolta = request.getParameter("dataHoraVolta");
    String observacaoConsulta = request.getParameter("observacao");

    String descricaoProntuario = request.getParameter("descricaoProntuario");
    String observacaoProntuario = request.getParameter("observacaoProntuario");

    try {
        String codigoStr = request.getParameter("codigo");
        if (codigoStr != null && !codigoStr.isEmpty()) {
            codigo = Integer.parseInt(codigoStr);
        }
        String pacienteCpfStr = request.getParameter("pacienteCpf");
        if (pacienteCpfStr != null && !pacienteCpfStr.isEmpty()) {
            pacienteCpf = Long.parseLong(pacienteCpfStr);
        }
        medicoCrm = request.getParameter("medicoCrm");
    } catch (NumberFormatException e) {
        request.getSession().setAttribute("msg", "Erro: Código ou CPF do Paciente inválido. Por favor, insira apenas números.");
        response.sendRedirect("home"); 
        return;
    }

    Paciente paciente = RepositorioPaciente.ler("" + pacienteCpf);
    Medico medico = RepositorioMedico.ler(medicoCrm);

    if (paciente == null) {
        request.getSession().setAttribute("msg", "Erro: Paciente com CPF " + pacienteCpf + " não encontrado.");
        response.sendRedirect("home"); 
        return;
    }
    if (medico == null) {
        request.getSession().setAttribute("msg", "Erro: Médico com CRM " + medicoCrm + " não encontrado.");
        response.sendRedirect("home"); 
        return;
    }

    Consulta c = new Consulta();
    c.setCodigo(codigo);
    c.setPaciente(paciente);
    c.setMedico(medico);
    c.setDataHora(dataHora);
    c.setDataHoraVolta(dataHoraVolta);
    c.setObservacao(observacaoConsulta);

    Prontuario prontuario = null;
    if (descricaoProntuario != null && !descricaoProntuario.isEmpty()) {
        prontuario = new Prontuario(descricaoProntuario, observacaoProntuario);
    }
    c.setProntuario(prontuario); 

    switch (op) {
        case "cadastrar": {
            if (RepositorioConsulta.ler(codigo) == null) {
                RepositorioConsulta.criar(c); 
                request.getSession().setAttribute("msg", "Consulta cadastrada com sucesso!");
            } else {
                request.getSession().setAttribute("msg", "Erro: Consulta com código " + codigo + " já existe!");
            }
            response.sendRedirect("home"); 
            break;
        }
        case "atualizar": {

            if (RepositorioConsulta.ler(codigo) != null) {
                RepositorioConsulta.atualizar(c); 
                request.getSession().setAttribute("msg", "Consulta atualizada com sucesso!");
            } else {
                request.getSession().setAttribute("msg", "Erro: Consulta com código " + codigo + " não encontrada para atualização.");
            }
             response.sendRedirect(request.getContextPath() + "/indexMedico.jsp");
            break;
        }
        case "excluir": { 
            response.sendRedirect("Consultas?op=listar");
            break;
        }
        default: {
            request.getSession().setAttribute("msg", "Operação POST inválida.");
            response.sendRedirect("home"); 
            break;
        }
    }
}

    @Override
    public String getServletInfo() {
        return "Controlador de Consultas";
    }
}