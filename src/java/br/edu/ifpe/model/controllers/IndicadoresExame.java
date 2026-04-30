
package br.edu.ifpe.model.controllers;

import br.edu.ifpe.recife.model.negocio.IndicadorExame;
import br.edu.ifpe.recife.model.repositorios.RepositorioIndicadorExame;
import java.io.IOException;
import java.io.PrintWriter;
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
@WebServlet(name = "IndicadoresExame", urlPatterns = {"/IndicadoresExame"})
public class IndicadoresExame extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String op = request.getParameter("op"); 
        if (op == null) {
            op = "listar";
        }

        switch (op) {
            case "listar": { 
                List<IndicadorExame> indicadores = RepositorioIndicadorExame.lerTudo();
                request.setAttribute("listaIndicadores", indicadores); 
                getServletContext().getRequestDispatcher("/exames/listaIndicadoresExame.jsp").forward(request, response);
                break;
            }
            case "exibirCadastro": { 
                request.setAttribute("acaoFormulario", "cadastrar"); 
                getServletContext().getRequestDispatcher("/exames/formIndicadorExame.jsp").forward(request, response);
                break;
            }
            case "exibirAlteracao": { 
                String codigoStr = request.getParameter("codigo");
                if (codigoStr != null && !codigoStr.isEmpty()) {
                    try {
                        int codigo = Integer.parseInt(codigoStr);
                        IndicadorExame i = RepositorioIndicadorExame.ler(codigo);

                        if (i == null) {
                            request.getSession().setAttribute("msg", "Erro: Indicador de Exame com código " + codigo + " não encontrado.");
                            response.sendRedirect("IndicadoresExame?op=listar");
                            return;
                        }
                        request.setAttribute("indicadorEmEdicao", i); 
                        request.setAttribute("acaoFormulario", "atualizar");
                        getServletContext().getRequestDispatcher("/exames/formIndicadorExame.jsp").forward(request, response);
                    } catch (NumberFormatException e) {
                        request.getSession().setAttribute("msg", "Erro: Código de indicador inválido.");
                        response.sendRedirect("IndicadoresExame?op=listar");
                    }
                } else {
                    request.getSession().setAttribute("msg", "Erro: Código não fornecido para alteração.");
                    response.sendRedirect("IndicadoresExame?op=listar");
                }
                break;
            }

            default: {
                request.getSession().setAttribute("msg", "Operação GET inválida.");
                response.sendRedirect("IndicadoresExame?op=listar");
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
            response.sendRedirect("IndicadoresExame?op=listar");
            return;
        }

        int codigo = 0;
        double minValor = 0.0;
        double maxValor = 0.0;
        String indicadorNome = request.getParameter("indicador"); 
        String descricao = request.getParameter("descricao");

        try {
            String codigoStr = request.getParameter("codigo");
            if (codigoStr != null && !codigoStr.isEmpty()) {
                codigo = Integer.parseInt(codigoStr);
            }
            String minValorStr = request.getParameter("minValor");
            if (minValorStr != null && !minValorStr.isEmpty()) {
                minValor = Double.parseDouble(minValorStr);
            }
            String maxValorStr = request.getParameter("maxValor");
            if (maxValorStr != null && !maxValorStr.isEmpty()) {
                maxValor = Double.parseDouble(maxValorStr);
            }
        } catch (NumberFormatException e) {
            request.getSession().setAttribute("msg", "Erro: Código, Valor Mínimo ou Valor Máximo inválidos. Por favor, insira apenas números.");
            response.sendRedirect("IndicadoresExame?op=listar"); 
            return;
        }

        IndicadorExame i = new IndicadorExame(codigo, indicadorNome, descricao, minValor, maxValor);

        switch (op) {
            case "cadastrar": {

                if (RepositorioIndicadorExame.ler(codigo) == null) {
                    RepositorioIndicadorExame.criar(i); 
                    request.getSession().setAttribute("msg", "Indicador de Exame " + indicadorNome + " cadastrado com sucesso!");
                } else {
                    request.getSession().setAttribute("msg", "Erro: Indicador de Exame com código " + codigo + " já existe!");
                }
                response.sendRedirect("IndicadoresExame?op=listar");
                break;
            }
            case "atualizar": {
                if (RepositorioIndicadorExame.ler(codigo) != null) {
                    RepositorioIndicadorExame.atualizar(i); 
                    request.getSession().setAttribute("msg", "Indicador de Exame " + indicadorNome + " atualizado com sucesso!");
                } else {
                    request.getSession().setAttribute("msg", "Erro: Indicador de Exame com código " + codigo + " não encontrado para atualização.");
                }
                response.sendRedirect("IndicadoresExame?op=listar");
                break;
            }
            case "excluir": { 
                if (codigo != 0) {
                    IndicadorExame iParaDeletar = RepositorioIndicadorExame.ler(codigo);
                    if (iParaDeletar != null) {
                        RepositorioIndicadorExame.deletar(iParaDeletar); 
                        request.getSession().setAttribute("msg", "Indicador de Exame " + iParaDeletar.getIndicador() + " deletado com sucesso!");
                    } else {
                        request.getSession().setAttribute("msg", "Erro: Indicador de Exame com código " + codigo + " não encontrado para deleção.");
                    }
                } else {
                    request.getSession().setAttribute("msg", "Erro: Código de indicador não fornecido ou inválido para deleção.");
                }
                response.sendRedirect("IndicadoresExame?op=listar");
                break;
            }
            default: {
                request.getSession().setAttribute("msg", "Operação POST inválida.");
                response.sendRedirect("IndicadoresExame?op=listar");
                break;
            }
        }
    }

    @Override
    public String getServletInfo() {
        return "Controlador Indicadores Exame"; 
    }

}