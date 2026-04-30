package br.edu.ifpe.model.controllers;

import br.edu.ifpe.recife.model.negocio.Paciente;
import br.edu.ifpe.recife.model.negocio.Medico;
import br.edu.ifpe.recife.model.repositorios.RepositorioPaciente;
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
@WebServlet(name = "Index", urlPatterns = {"/index", "/home"})
public class IndexController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Paciente> pacientes = RepositorioPaciente.lerTudo();
        List<Medico> medicos = RepositorioMedico.lerTudo();

        request.setAttribute("listaPacientes", pacientes);
        request.setAttribute("listaMedicos", medicos);


        getServletContext().getRequestDispatcher("/index.jsp").forward(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Controller para a página inicial.";
    }
}
