package br.edu.ifpe.model.controllers;

import br.edu.ifpe.recife.model.negocio.Exame;
import br.edu.ifpe.recife.model.negocio.ItemExame;
import br.edu.ifpe.recife.model.negocio.IndicadorExame;
import br.edu.ifpe.recife.model.negocio.Consulta;
import br.edu.ifpe.recife.model.negocio.Prontuario;
import br.edu.ifpe.recife.model.repositorios.RepositorioExame;
import br.edu.ifpe.recife.model.repositorios.RepositorioItemExame;
import br.edu.ifpe.recife.model.repositorios.RepositorioIndicadorExame;
import br.edu.ifpe.recife.model.repositorios.RepositorioConsulta;
import br.edu.ifpe.recife.model.repositorios.RepositorioProntuario;

import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "Exames", urlPatterns = {"/Exames"})
public class Exames extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String op = request.getParameter("op");

        if (op == null) {
            op = "listar";
        }

        switch (op) {
            case "listar": {
                List<Exame> exames = RepositorioExame.lerTudo();
                request.setAttribute("listaExames", exames);
                getServletContext().getRequestDispatcher("/exames/listaExames.jsp").forward(request, response);
                return;
            }
            case "exibirCadastro": {
                request.setAttribute("acaoFormulario", "cadastrar");
                getServletContext().getRequestDispatcher("/exames/formExame.jsp").forward(request, response);
                return;
            }
            case "exibirAlteracao": {
                String codigoStr = request.getParameter("codigo");
                if (codigoStr == null || codigoStr.isEmpty()) {
                    request.getSession().setAttribute("msg", "Erro: Código não fornecido para alteração.");
                    response.sendRedirect("Exames?op=listar");
                    return;
                }
                try {
                    int codigo = Integer.parseInt(codigoStr);
                    Exame e = RepositorioExame.ler(codigo);

                    if (e == null) {
                        request.getSession().setAttribute("msg", "Erro: Exame com código " + codigo + " não encontrado.");
                        response.sendRedirect("Exames?op=listar");
                        return;
                    }
                    request.setAttribute("exameEmEdicao", e);
                    request.setAttribute("acaoFormulario", "atualizar");
                    getServletContext().getRequestDispatcher("/exames/formExame.jsp").forward(request, response);
                    return;
                } catch (NumberFormatException exception) {
                    request.getSession().setAttribute("msg", "Erro: Código de exame inválido.");
                    response.sendRedirect("Exames?op=listar");
                    return;
                }
            }
            case "gerenciarItens": {
                String codigoExameStr = request.getParameter("codigo");
                if (codigoExameStr == null || codigoExameStr.isEmpty()) {
                    request.getSession().setAttribute("msg", "Erro: Código de exame não fornecido para gerenciar itens.");
                    response.sendRedirect("Exames?op=listar");
                    return;
                }
                try {
                    int codigoExame = Integer.parseInt(codigoExameStr);
                    Exame e = RepositorioExame.ler(codigoExame);

                    if (e == null) {
                        request.getSession().setAttribute("msg", "Erro: Exame com código " + codigoExame + " não encontrado para gerenciar itens.");
                        response.sendRedirect("Exames?op=listar");
                        return;
                    }

                    request.setAttribute("exameParaItens", e);
                    request.setAttribute("listaIndicadores", RepositorioIndicadorExame.lerTudo());
                    getServletContext().getRequestDispatcher("/exames/gerenciarItensExame.jsp").forward(request, response);
                    return;

                } catch (NumberFormatException exception) {
                    request.getSession().setAttribute("msg", "Erro: Código de exame inválido para gerenciar itens.");
                    response.sendRedirect("Exames?op=listar");
                    return;
                }
            }
            default: {
                request.getSession().setAttribute("msg", "Operação POST inválida.");
                response.sendRedirect("Exames?op=listar");
                return;
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String op = request.getParameter("op");

        if (op == null) {
            request.getSession().setAttribute("msg", "Operação POST não especificada.");
            response.sendRedirect("Exames?op=listar");
            return;
        }

        switch (op) {
            case "cadastrar": { 
                int codigo = 0;
                String observacaoExame = request.getParameter("observacaoExame");
                String codigoProntuarioStr = request.getParameter("codigoProntuario");
                
                String[] itemIndicadorExameCodigosStr = request.getParameterValues("itemIndicadorExameCodigo");


                try {
                    String codigoStr = request.getParameter("codigo");
                    if (codigoStr != null && !codigoStr.isEmpty()) {
                        codigo = Integer.parseInt(codigoStr);
                    }
                    if (codigoProntuarioStr == null || codigoProntuarioStr.isEmpty()) {
                        throw new NumberFormatException("Código do prontuário (consulta) não fornecido.");
                    }
                    
                } catch (NumberFormatException e) {
                    request.getSession().setAttribute("msg", "Erro: Código do Exame ou Prontuário inválido. " + e.getMessage());
                    String codigoConsultaParaVoltar = request.getParameter("codigoProntuario");
                    response.sendRedirect("Consultas?op=iniciarAtendimento&codigo=" + codigoConsultaParaVoltar);
                    return;
                }

                Exame e = RepositorioExame.ler(codigo); 

                if (e == null) { 
                    e = new Exame(); 
                    e.setCodigo(codigo);
                    e.setObservacao(observacaoExame);
                    RepositorioExame.criar(e);

                    if (itemIndicadorExameCodigosStr != null) {
                        for (String indicadorCodigoStr : itemIndicadorExameCodigosStr) {
                            try {
                                int indicadorCodigo = Integer.parseInt(indicadorCodigoStr);
                                IndicadorExame indicador = RepositorioIndicadorExame.ler(indicadorCodigo);
                                if (indicador != null) {
                                    ItemExame item = new ItemExame(0, "", "", indicador); 
                                    RepositorioItemExame.criar(item);
                                    if (e.getItensExame() == null) {
                                        e.setItensExame(new ArrayList<>());
                                    }
                                    e.getItensExame().add(item);
                                }
                            } catch (NumberFormatException ex) {

                            }
                        }
                    }

                    try {
                        int codigoProntuarioInt = Integer.parseInt(codigoProntuarioStr);
                        Consulta consultaDoProntuario = RepositorioConsulta.ler(codigoProntuarioInt);
                        if (consultaDoProntuario != null && consultaDoProntuario.getProntuario() != null) {
                            Prontuario prontuarioAlvo = consultaDoProntuario.getProntuario();
                            prontuarioAlvo.setExame(e);
                            RepositorioProntuario.atualizar(prontuarioAlvo);
                            request.getSession().setAttribute("msg", "Exame cadastrado e associado ao prontuário com sucesso!");
                        } else {
                            request.getSession().setAttribute("msg", "Exame cadastrado, mas não foi possível associar ao prontuário (Prontuário/Consulta não encontrados).");
                        }
                    } catch (NumberFormatException eAssoc) {
                         request.getSession().setAttribute("msg", "Exame cadastrado, mas código do prontuário inválido para associação.");
                    }

                } else { 
                    e.setObservacao(observacaoExame);
                    RepositorioExame.atualizar(e); 

                    if (itemIndicadorExameCodigosStr != null) { 
                        for (String indicadorCodigoStr : itemIndicadorExameCodigosStr) {
                            try {
                                int indicadorCodigo = Integer.parseInt(indicadorCodigoStr);
                                IndicadorExame indicador = RepositorioIndicadorExame.ler(indicadorCodigo);
                                if (indicador != null) {
                                    ItemExame item = new ItemExame(0, "", "", indicador);
                                    RepositorioItemExame.criar(item);
                                    if (e.getItensExame() == null) {
                                        e.setItensExame(new ArrayList<>());
                                    }
                                    e.getItensExame().add(item);
                                }
                            } catch (NumberFormatException ex) {

                            }
                        }
                    }
                    request.getSession().setAttribute("msg", "Itens adicionados ao exame existente!");
                }

                response.sendRedirect("Consultas?op=iniciarAtendimento&codigo=" + codigoProntuarioStr);
                return;
            }
            case "atualizar": {
                int codigo = 0;
                String observacaoExame = request.getParameter("observacaoExame");

                try {
                    String codigoStr = request.getParameter("codigo");
                    if (codigoStr != null && !codigoStr.isEmpty()) {
                        codigo = Integer.parseInt(codigoStr);
                    }
                } catch (NumberFormatException e) {
                    request.getSession().setAttribute("msg", "Erro: Código do Exame inválido para atualização. Por favor, insira apenas números.");
                    response.sendRedirect("Exames?op=exibirAlteracao&codigo=" + codigo);
                    return;
                }

                Exame e = RepositorioExame.ler(codigo);
                if (e != null) {
                    e.setObservacao(observacaoExame);
                    RepositorioExame.atualizar(e);
                    request.getSession().setAttribute("msg", "Exame atualizado com sucesso!");
                } else {
                    request.getSession().setAttribute("msg", "Erro: Exame com código " + codigo + " não encontrado para atualização.");
                }
                response.sendRedirect("Exames?op=listar");
                return;
            }
            case "excluir": {
                int codigo = 0;
                try {
                    String codigoStr = request.getParameter("codigo");
                    if (codigoStr != null && !codigoStr.isEmpty()) {
                        codigo = Integer.parseInt(codigoStr);
                    }
                } catch (NumberFormatException e) {
                    request.getSession().setAttribute("msg", "Erro: Código de exame inválido para deleção.");
                    response.sendRedirect("Exames?op=listar");
                    return;
                }

                if (codigo != 0) {
                    Exame eParaDeletar = RepositorioExame.ler(codigo);
                    if (eParaDeletar != null) {
                        List<Consulta> todasConsultas = RepositorioConsulta.lerTudo();
                        for(Consulta cons : todasConsultas) {
                            if (cons.getProntuario() != null && cons.getProntuario().getExame() != null && cons.getProntuario().getExame().getCodigo() == codigo) {
                                cons.getProntuario().setExame(null);
                                RepositorioProntuario.atualizar(cons.getProntuario());
                                break;
                            }
                        }
                        RepositorioExame.deletar(eParaDeletar);
                        request.getSession().setAttribute("msg", "Exame com código " + codigo + " deletado com sucesso!");
                    } else {
                        request.getSession().setAttribute("msg", "Erro: Exame com código " + codigo + " não encontrado para deleção.");
                    }
                } else {
                    request.getSession().setAttribute("msg", "Erro: Código de exame não fornecido ou inválido para deleção.");
                }
                response.sendRedirect("Exames?op=listar");
                return;
            }
            case "adicionarItem": {
                int codigoExame = 0;
                int itemCodigo = 0;
                String valorIndicador = request.getParameter("valorIndicador");
                String itemObservacao = request.getParameter("itemObservacao");
                int indicadorExameCodigo = 0;

                try {
                    String codigoExameStr = request.getParameter("codigoExame");
                    if (codigoExameStr != null && !codigoExameStr.isEmpty()) {
                        codigoExame = Integer.parseInt(codigoExameStr);
                    }
                    String itemCodigoStr = request.getParameter("itemCodigo");
                    if (itemCodigoStr != null && !itemCodigoStr.isEmpty()) {
                        itemCodigo = Integer.parseInt(itemCodigoStr);
                    }
                    String indicadorExameCodigoStr = request.getParameter("itemIndicadorExameCodigo");
                    if (indicadorExameCodigoStr != null && !indicadorExameCodigoStr.isEmpty()) {
                        indicadorExameCodigo = Integer.parseInt(indicadorExameCodigoStr);
                    }
                } catch (NumberFormatException e) {
                    request.getSession().setAttribute("msg", "Erro: Dados numéricos inválidos para o item do exame. " + e.getMessage());
                    String codigoConsultaParaVoltar = request.getParameter("codigoProntuario");
                    response.sendRedirect("Exames?op=gerenciarItens&codigo=" + codigoExame);
                    return;
                }

                Exame e = RepositorioExame.ler(codigoExame);
                IndicadorExame indicador = RepositorioIndicadorExame.ler(indicadorExameCodigo);

                if (e == null || indicador == null) {
                    request.getSession().setAttribute("msg", "Erro: Exame ou Indicador de Exame não encontrados para adicionar item.");
                    response.sendRedirect("Exames?op=gerenciarItens&codigo=" + codigoExame);
                    return;
                }

                ItemExame novoItem = new ItemExame(itemCodigo, valorIndicador, itemObservacao, indicador);

                if (novoItem.getCodigo() == 0) {
                    RepositorioItemExame.criar(novoItem);
                } else {
                    RepositorioItemExame.atualizar(novoItem);
                }

                request.getSession().setAttribute("msg", "Item de Exame adicionado/atualizado com sucesso!");
                response.sendRedirect("Exames?op=gerenciarItens&codigo=" + codigoExame);
                return;
            }
            case "excluirItem": {
                int codigoExame = 0;
                int itemCodigo = 0;
                try {
                    String codigoExameStr = request.getParameter("codigoExame");
                    if (codigoExameStr != null && !codigoExameStr.isEmpty()) {
                        codigoExame = Integer.parseInt(codigoExameStr);
                    }
                    String itemCodigoStr = request.getParameter("itemCodigo");
                    if (itemCodigoStr != null && !itemCodigoStr.isEmpty()) {
                        itemCodigo = Integer.parseInt(itemCodigoStr);
                    }
                } catch (NumberFormatException e) {
                    request.getSession().setAttribute("msg", "Erro: Código de exame ou item inválido para exclusão.");
                    response.sendRedirect("Exames?op=gerenciarItens&codigo=" + codigoExame);
                    return;
                }

                ItemExame itemParaDeletar = RepositorioItemExame.ler(itemCodigo);
                if (itemParaDeletar != null) {
                    RepositorioItemExame.deletar(itemParaDeletar);
                    request.getSession().setAttribute("msg", "Item de Exame deletado com sucesso!");
                } else {
                    request.getSession().setAttribute("msg", "Erro: Item de Exame com código " + itemCodigo + " não encontrado para deleção.");
                }
                response.sendRedirect("Exames?op=gerenciarItens&codigo=" + codigoExame);
                return;
            }
            default: {
                request.getSession().setAttribute("msg", "Operação POST inválida.");
                response.sendRedirect("Exames?op=listar");
                return;
            }
        }
    }

    @Override
    public String getServletInfo() {
        return "Controlador de Exames";
    }
}