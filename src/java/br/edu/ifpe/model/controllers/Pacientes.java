package br.edu.ifpe.model.controllers;

import br.edu.ifpe.recife.model.negocio.Paciente;
import br.edu.ifpe.recife.model.repositorios.RepositorioPaciente;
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
@WebServlet(name = "Pacientes", urlPatterns = {"/Pacientes"})
public class Pacientes extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String op = request.getParameter("op");

        if (op == null) {
            op = "listar";
        }

        switch (op) {
            case "listar": {

                List<Paciente> pacientes = RepositorioPaciente.lerTudo();
                request.setAttribute("pacientes", pacientes);
                getServletContext().getRequestDispatcher("/listaPacientes.jsp").forward(request, response);
                return; 
            }
            case "exibirCadastro": {
                getServletContext().getRequestDispatcher("/cadastroPaciente.jsp").forward(request, response);
                return;
            }
            case "exibirAlteracao": {
                String cpf = request.getParameter("cpf");

                return;
            }
            case "excluir": { 
                String cpf = request.getParameter("cpf");
                return;
            }
            default: {
                request.getSession().setAttribute("msg", "Operação GET inválida.");
                response.sendRedirect("Medicos?op=exibirLogin");
                return;
            }
        }
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String op = request.getParameter("op");

        String cpfStr = request.getParameter("cpf");
        long cpf = 0;
        if (cpfStr != null && !cpfStr.isEmpty()) {
            try {
                cpf = Long.parseLong(cpfStr);
            } catch (NumberFormatException e) {
                request.getSession().setAttribute("msg", "Erro: CPF inválido. Por favor, insira apenas números.");
                response.sendRedirect("Pacientes?op=exibirCadastro");
                return;
            }
        } else {
             request.getSession().setAttribute("msg", "Erro: CPF não pode ser vazio.");
             response.sendRedirect("Pacientes?op=exibirCadastro");
             return;
        }

        String nome = request.getParameter("nome");
        String endereco = request.getParameter("endereco");
        String contato = request.getParameter("contato");
        String plano = request.getParameter("plano");

        Paciente p = new Paciente(cpfStr, nome, endereco, contato, plano);

        if ("cadastrar".equals(op)) {

            if (RepositorioPaciente.ler(cpfStr) != null) { 
                request.getSession().setAttribute("msg", "Erro: Paciente com CPF " + cpfStr + " já cadastrado!");
                response.sendRedirect("index"); 
                return;
            }
            RepositorioPaciente.cadastrar(p);
            request.getSession().setAttribute("msg", "Paciente cadastrado com sucesso!");
            response.sendRedirect("index");
        } else if ("alterar".equals(op)) {

            if (RepositorioPaciente.ler(cpfStr) == null) { 
                request.getSession().setAttribute("msg", "Erro: Paciente com CPF " + cpfStr + " não encontrado para alteração!");
                response.sendRedirect("Pacientes?op=listar");
                return;
            }
            RepositorioPaciente.atualizar(p);
            request.getSession().setAttribute("msg", "Paciente alterado com sucesso!");
        } else if ("excluir".equals(op)) {
             if (RepositorioPaciente.ler(cpfStr) == null) { 
                request.getSession().setAttribute("msg", "Erro: Paciente com CPF " + cpfStr + " não encontrado para exclusão!");
                response.sendRedirect("Pacientes?op=listar");
                return;
            }
            RepositorioPaciente.deletar(p);
            request.getSession().setAttribute("msg", "Paciente deletado com sucesso!");
        } else { 
            request.getSession().setAttribute("msg", "Operação POST inválida.");
            response.sendRedirect("home"); 
            return;
        }
       
    }

    @Override
    public String getServletInfo() {
        return "Controlador MVC para as operações de Paciente.";
    }
}