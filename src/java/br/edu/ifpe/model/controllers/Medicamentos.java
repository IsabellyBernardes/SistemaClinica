package br.edu.ifpe.model.controllers;

import br.edu.ifpe.recife.model.negocio.Medicamento;
import br.edu.ifpe.recife.model.repositorios.RepositorioMedicamento;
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
@WebServlet(name = "Medicamentos", urlPatterns = {"/Medicamentos"})
public class Medicamentos extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String op = request.getParameter("op"); 

        if (op == null) {
            op = "listar";
        }

        switch (op) {
            case "listar": {
                List<Medicamento> medicamentos = RepositorioMedicamento.lerTudo();
                request.setAttribute("listaMedicamentos", medicamentos);
                getServletContext().getRequestDispatcher("/medicamentos/listaMedicamentos.jsp").forward(request, response);
                break;
            }
            case "exibirCadastro": { 
                request.setAttribute("acaoFormulario", "cadastrar"); 
                getServletContext().getRequestDispatcher("/medicamentos/formMedicamento.jsp").forward(request, response);
                break;
            }
            case "exibirAlteracao": { 
                String codigoStr = request.getParameter("codigo");
                if (codigoStr != null && !codigoStr.isEmpty()) {
                    try {
                        int codigo = Integer.parseInt(codigoStr);
                        Medicamento m = RepositorioMedicamento.ler(codigo);
                        request.setAttribute("medicamentoEmEdicao", m); 
                        request.setAttribute("acaoFormulario", "atualizar"); 
                        getServletContext().getRequestDispatcher("/medicamentos/formMedicamento.jsp").forward(request, response);
                    } catch (NumberFormatException e) {
                        request.getSession().setAttribute("msg", "Erro: Código de medicamento inválido.");
                        response.sendRedirect("Medicamentos?op=listar");
                    }
                } else {
                    request.getSession().setAttribute("msg", "Erro: Código não fornecido para alteração.");
                    response.sendRedirect("Medicamentos?op=listar");
                }
                break;
            }
            default: { 
                request.getSession().setAttribute("msg", "Operação GET inválida.");
                response.sendRedirect("Medicamentos?op=listar");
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
            response.sendRedirect("Medicamentos?op=listar");
            return;
        }

        int codigo = 0;
        int dosagem = 0;
        String nome = request.getParameter("nome");
        String tipo = request.getParameter("tipoDosagem");
        String descricao = request.getParameter("descricao");
        String observacao = request.getParameter("observacao");

        try {
            String codigoStr = request.getParameter("codigo");
            if (codigoStr != null && !codigoStr.isEmpty()) {
                codigo = Integer.parseInt(codigoStr);
            }
            String dosagemStr = request.getParameter("dosagem");
            if (dosagemStr != null && !dosagemStr.isEmpty()) {
                dosagem = Integer.parseInt(dosagemStr);
            }
        } catch (NumberFormatException e) {
            request.getSession().setAttribute("msg", "Erro: Código ou Dosagem inválidos. Por favor, insira apenas números.");
            response.sendRedirect("Medicamentos?op=listar");
            return;
        }

        Medicamento m = new Medicamento(codigo, nome, dosagem, tipo, descricao, observacao);
        
        switch (op) {
            case "cadastrar": {
                if (RepositorioMedicamento.ler(codigo) == null) {
                    RepositorioMedicamento.criar(m); 
                    request.getSession().setAttribute("msg", "Medicamento " + nome + " cadastrado com sucesso!");
                } else {
                    request.getSession().setAttribute("msg", "Erro: Medicamento com código " + codigo + " já existe!");
                }
                response.sendRedirect("Medicamentos?op=listar");
                break;
            }
            case "atualizar": {
                if (RepositorioMedicamento.ler(codigo) != null) {
                    RepositorioMedicamento.atualizar(m); 
                    request.getSession().setAttribute("msg", "Medicamento " + nome + " atualizado com sucesso!");
                } else {
                    request.getSession().setAttribute("msg", "Erro: Medicamento com código " + codigo + " não encontrado para atualização.");
                }
                response.sendRedirect("Medicamentos?op=listar");
                break;
            }
            case "excluir": { 
                if (codigo != 0) {
                    Medicamento mParaDeletar = RepositorioMedicamento.ler(codigo);
                    if (mParaDeletar != null) {
                        RepositorioMedicamento.deletar(mParaDeletar); 
                        request.getSession().setAttribute("msg", "Medicamento " + mParaDeletar.getNome() + " deletado com sucesso!");
                    } else {
                        request.getSession().setAttribute("msg", "Erro: Medicamento com código " + codigo + " não encontrado para deleção.");
                    }
                } else {
                    request.getSession().setAttribute("msg", "Erro: Código de medicamento não fornecido ou inválido para deleção.");
                }
                response.sendRedirect("Medicamentos?op=listar");
                break;
            }
            default: {
                request.getSession().setAttribute("msg", "Operação POST inválida.");
                response.sendRedirect("Medicamentos?op=listar");
                break;
            }
        }
    }

    @Override
    public String getServletInfo() {
        return "Controlador medicamentos";
    }
}