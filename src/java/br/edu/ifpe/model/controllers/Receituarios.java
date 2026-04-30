package br.edu.ifpe.model.controllers;

import br.edu.ifpe.recife.model.negocio.Receituario;
import br.edu.ifpe.recife.model.negocio.ItemReceituario;
import br.edu.ifpe.recife.model.negocio.Medicamento;
import br.edu.ifpe.recife.model.negocio.Consulta;
import br.edu.ifpe.recife.model.negocio.Prontuario;
import br.edu.ifpe.recife.model.repositorios.RepositorioReceituario;
import br.edu.ifpe.recife.model.repositorios.RepositorioItemReceituario;
import br.edu.ifpe.recife.model.repositorios.RepositorioMedicamento;
import br.edu.ifpe.recife.model.repositorios.RepositorioConsulta;
import br.edu.ifpe.recife.model.repositorios.RepositorioProntuario;


import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "Receituarios", urlPatterns = {"/Receituarios"})
public class Receituarios extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String op = request.getParameter("op");

        if (op == null) {
            op = "listar";
        }

        switch (op) {
            case "listar": {
                List<Receituario> receituarios = RepositorioReceituario.lerTudo();
                request.setAttribute("listaReceituarios", receituarios);
                getServletContext().getRequestDispatcher("/receituarios/listaReceituarios.jsp").forward(request, response);
                return;
            }
            case "exibirCadastro": {
                List<Medicamento> medicamentos = RepositorioMedicamento.lerTudo();
                request.setAttribute("listaMedicamentos", medicamentos); 
                request.setAttribute("acaoFormulario", "cadastrar");
                getServletContext().getRequestDispatcher("/receituarios/formReceituario.jsp").forward(request, response);
                return;
            }
            case "exibirAlteracao": {
                String codigoStr = request.getParameter("codigo");
                if (codigoStr == null || codigoStr.isEmpty()) { 
                    request.getSession().setAttribute("msg", "Erro: Código não fornecido para alteração.");
                    response.sendRedirect("Receituarios?op=listar");
                    return;
                }
                try {
                    int codigo = Integer.parseInt(codigoStr);
                    Receituario r = RepositorioReceituario.ler(codigo);

                    if (r == null) {
                        request.getSession().setAttribute("msg", "Erro: Receituário com código " + codigo + " não encontrado.");
                        response.sendRedirect("Receituarios?op=listar");
                        return;
                    }
                    request.setAttribute("receituarioEmEdicao", r);
                    request.setAttribute("acaoFormulario", "atualizar");
                    getServletContext().getRequestDispatcher("/receituarios/formReceituario.jsp").forward(request, response);
                    return;
                } catch (NumberFormatException e) {
                    request.getSession().setAttribute("msg", "Erro: Código de receituário inválido.");
                    response.sendRedirect("Receituarios?op=listar");
                    return;
                }
            }
            case "gerenciarItens": {
                String codigoReceituarioStr = request.getParameter("codigo");
                if (codigoReceituarioStr == null || codigoReceituarioStr.isEmpty()) {
                    request.getSession().setAttribute("msg", "Erro: Código de receituário não fornecido para gerenciar itens.");
                    response.sendRedirect("Receituarios?op=listar");
                    return;
                }
                try {
                    int codigoReceituario = Integer.parseInt(codigoReceituarioStr);
                    Receituario r = RepositorioReceituario.ler(codigoReceituario);

                    if (r == null) {
                        request.getSession().setAttribute("msg", "Erro: Receituário com código " + codigoReceituario + " não encontrado para gerenciar itens.");
                        response.sendRedirect("Receituarios?op=listar");
                        return;
                    }
                    
                    request.setAttribute("receituarioParaItens", r);
                    request.setAttribute("listaMedicamentos", RepositorioMedicamento.lerTudo());
                    getServletContext().getRequestDispatcher("/gerenciarItensReceituario.jsp").forward(request, response);
                    return;

                } catch (NumberFormatException e) {
                    request.getSession().setAttribute("msg", "Erro: Código de receituário inválido para gerenciar itens.");
                    response.sendRedirect("Receituarios?op=listar");
                    return;
                }
            }
            default: {
                request.getSession().setAttribute("msg", "Operação GET inválida.");
                response.sendRedirect("Receituarios?op=listar");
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
            response.sendRedirect("Receituarios?op=listar");
            return;
        }

        switch (op) {
            case "cadastrar": { 
                int codigoReceituario = 0; 
                String observacaoReceituario = request.getParameter("observacaoReceituario");
                String codigoProntuarioStr = request.getParameter("codigoProntuario"); 

                int itemMedicamentoCodigo = 0;
                int itemDosagem = 0;
                int itemIntervalo = 0;
                String itemObservacao = request.getParameter("itemObservacao");


                try {
                    String codigoStr = request.getParameter("codigo");
                    if (codigoStr != null && !codigoStr.isEmpty()) {
                        codigoReceituario = Integer.parseInt(codigoStr);
                    }
                    if (codigoProntuarioStr == null || codigoProntuarioStr.isEmpty()) {
                        throw new NumberFormatException("Código do prontuário (consulta) não fornecido.");
                    }

                    String itemMedicamentoCodigoStr = request.getParameter("itemMedicamentoCodigo");
                    String itemDosagemStr = request.getParameter("itemDosagem");
                    String itemIntervaloStr = request.getParameter("itemIntervalo");

                    if (itemMedicamentoCodigoStr != null && !itemMedicamentoCodigoStr.isEmpty()) {
                        itemMedicamentoCodigo = Integer.parseInt(itemMedicamentoCodigoStr);
                    } else { throw new NumberFormatException("Código do medicamento não pode ser vazio."); }
                    if (itemDosagemStr != null && !itemDosagemStr.isEmpty()) {
                        itemDosagem = Integer.parseInt(itemDosagemStr);
                    } else { throw new NumberFormatException("Dosagem não pode ser vazia."); }
                    if (itemIntervaloStr != null && !itemIntervaloStr.isEmpty()) {
                        itemIntervalo = Integer.parseInt(itemIntervaloStr);
                    } else { throw new NumberFormatException("Intervalo não pode ser vazio."); }

                } catch (NumberFormatException e) {
                    request.getSession().setAttribute("msg", "Erro: Dados numéricos inválidos para o Receituário ou Item. " + e.getMessage());
                    String codigoConsultaParaVoltar = request.getParameter("codigoProntuario"); 
                    response.sendRedirect("Consultas?op=iniciarAtendimento&codigo=" + codigoConsultaParaVoltar);
                    return;
                }

                Receituario r = RepositorioReceituario.ler(codigoReceituario); 

                if (r == null) { 
                    r = new Receituario(); 
                    r.setCodigo(codigoReceituario);
                    r.setObservacao(observacaoReceituario);
                    RepositorioReceituario.criar(r);

                    try {
                        int codigoProntuarioInt = Integer.parseInt(codigoProntuarioStr);
                        Consulta consultaDoProntuario = RepositorioConsulta.ler(codigoProntuarioInt);
                        if (consultaDoProntuario != null && consultaDoProntuario.getProntuario() != null) {
                            Prontuario prontuarioAlvo = consultaDoProntuario.getProntuario();
                            prontuarioAlvo.setReceituario(r);
                            RepositorioProntuario.atualizar(prontuarioAlvo);
                            request.getSession().setAttribute("msg", "Receituário criado e associado ao prontuário com o primeiro item!");
                        } else {
                            request.getSession().setAttribute("msg", "Receituário criado, mas não associado ao prontuário (Prontuário/Consulta não encontrados).");
                        }
                    } catch (NumberFormatException e) {
                         request.getSession().setAttribute("msg", "Receituário criado, mas código do prontuário inválido para associação.");
                    }


                } else { 
                    r.setObservacao(observacaoReceituario); 
                    RepositorioReceituario.atualizar(r); 
                    request.getSession().setAttribute("msg", "Item adicionado ao receituário existente!");
                }

                Medicamento medicamentoInicial = RepositorioMedicamento.ler(itemMedicamentoCodigo);
                if (medicamentoInicial == null) {
                    request.getSession().setAttribute("msg", "Erro: Medicamento selecionado para o item não encontrado.");
                    response.sendRedirect("Consultas?op=iniciarAtendimento&codigo=" + codigoProntuarioStr);
                    return;
                }
                ItemReceituario itemInicial = new ItemReceituario(0, itemDosagem, itemIntervalo, itemObservacao, medicamentoInicial);
                RepositorioItemReceituario.criar(itemInicial);

                if (r.getItensReceituario() == null) {
                    r.setItensReceituario(new ArrayList<>());
                }
                r.getItensReceituario().add(itemInicial);

                response.sendRedirect("Consultas?op=iniciarAtendimento&codigo=" + codigoProntuarioStr);
                return;
            }
            case "atualizar": { 
                int codigo = 0;
                String observacaoReceituario = request.getParameter("observacaoReceituario");

                try {
                    String codigoStr = request.getParameter("codigo");
                    if (codigoStr != null && !codigoStr.isEmpty()) {
                        codigo = Integer.parseInt(codigoStr);
                    }
                } catch (NumberFormatException e) {
                    request.getSession().setAttribute("msg", "Erro: Código do Receituário inválido para atualização. Por favor, insira apenas números.");
                    response.sendRedirect("Receituarios?op=exibirAlteracao&codigo=" + codigo);
                    return;
                }

                Receituario r = RepositorioReceituario.ler(codigo);
                if (r != null) {
                    r.setObservacao(observacaoReceituario);
                    RepositorioReceituario.atualizar(r);
                    request.getSession().setAttribute("msg", "Receituário atualizado com sucesso!");
                } else {
                    request.getSession().setAttribute("msg", "Erro: Receituário com código " + codigo + " não encontrado para atualização.");
                }
                response.sendRedirect("Receituarios?op=listar");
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
                    request.getSession().setAttribute("msg", "Erro: Código de receituário inválido para deleção.");
                    response.sendRedirect("Receituarios?op=listar");
                    return;
                }

                if (codigo != 0) {
                    Receituario rParaDeletar = RepositorioReceituario.ler(codigo);
                    if (rParaDeletar != null) {
                        List<Consulta> todasConsultas = RepositorioConsulta.lerTudo();
                        for(Consulta cons : todasConsultas) {
                            if (cons.getProntuario() != null && cons.getProntuario().getReceituario() != null && cons.getProntuario().getReceituario().getCodigo() == codigo) {
                                cons.getProntuario().setReceituario(null);
                                RepositorioProntuario.atualizar(cons.getProntuario());
                                break;
                            }
                        }
                        RepositorioReceituario.deletar(rParaDeletar);
                        request.getSession().setAttribute("msg", "Receituário com código " + codigo + " deletado com sucesso!");
                    } else {
                        request.getSession().setAttribute("msg", "Erro: Receituário com código " + codigo + " não encontrado para deleção.");
                    }
                } else {
                    request.getSession().setAttribute("msg", "Erro: Código de receituário não fornecido ou inválido para deleção.");
                }
                response.sendRedirect("Receituarios?op=listar");
                return;
            }
            case "adicionarItem": { 
                int codigoReceituario = 0;
                int itemCodigo = 0;
                int itemDosagem = 0;
                int itemIntervalo = 0;
                String itemObservacao = request.getParameter("itemObservacao");
                int medicamentoCodigo = 0;

                try {
                    String codigoReceituarioStr = request.getParameter("codigoReceituario");
                    if (codigoReceituarioStr != null && !codigoReceituarioStr.isEmpty()) {
                        codigoReceituario = Integer.parseInt(codigoReceituarioStr);
                    }
                    String itemCodigoStr = request.getParameter("itemCodigo");
                    if (itemCodigoStr != null && !itemCodigoStr.isEmpty()) {
                        itemCodigo = Integer.parseInt(itemCodigoStr);
                    }
                    String itemDosagemStr = request.getParameter("itemDosagem");
                    if (itemDosagemStr != null && !itemDosagemStr.isEmpty()) {
                        itemDosagem = Integer.parseInt(itemDosagemStr);
                    }
                    String itemIntervaloStr = request.getParameter("itemIntervalo");
                    if (itemIntervaloStr != null && !itemIntervaloStr.isEmpty()) {
                        itemIntervalo = Integer.parseInt(itemIntervaloStr);
                    }
                    String medicamentoCodigoStr = request.getParameter("itemMedicamentoCodigo");
                    if (medicamentoCodigoStr != null && !medicamentoCodigoStr.isEmpty()) {
                        medicamentoCodigo = Integer.parseInt(medicamentoCodigoStr);
                    }
                } catch (NumberFormatException e) {
                    request.getSession().setAttribute("msg", "Erro: Dados numéricos inválidos para o item do receituário. " + e.getMessage());
                    String codigoConsultaParaVoltar = request.getParameter("codigoProntuario"); 
                    response.sendRedirect("Receituarios?op=gerenciarItens&codigo=" + codigoReceituario);
                    return;
                }

                Receituario r = RepositorioReceituario.ler(codigoReceituario);
                Medicamento med = RepositorioMedicamento.ler(medicamentoCodigo);

                if (r == null || med == null) {
                    request.getSession().setAttribute("msg", "Erro: Receituário ou Medicamento não encontrados para adicionar item.");
                    response.sendRedirect("Receituarios?op=gerenciarItens&codigo=" + codigoReceituario);
                    return;
                }

                ItemReceituario novoItem = new ItemReceituario(itemCodigo, itemDosagem, itemIntervalo, itemObservacao, med);
                
                if (novoItem.getCodigo() == 0) {
                    RepositorioItemReceituario.criar(novoItem);
                } else {
                    RepositorioItemReceituario.atualizar(novoItem);
                }

                request.getSession().setAttribute("msg", "Item de Receituário adicionado/atualizado com sucesso!");
                response.sendRedirect("Receituarios?op=gerenciarItens&codigo=" + codigoReceituario);
                return;
            }
            case "excluirItem": {
                int codigoReceituario = 0;
                int itemCodigo = 0;
                try {
                    String codigoReceituarioStr = request.getParameter("codigoReceituario");
                    if (codigoReceituarioStr != null && !codigoReceituarioStr.isEmpty()) {
                        codigoReceituario = Integer.parseInt(codigoReceituarioStr);
                    }
                    String itemCodigoStr = request.getParameter("itemCodigo");
                    if (itemCodigoStr != null && !itemCodigoStr.isEmpty()) {
                        itemCodigo = Integer.parseInt(itemCodigoStr);
                    }
                } catch (NumberFormatException e) {
                    request.getSession().setAttribute("msg", "Erro: Código de receituário ou item inválido para exclusão.");
                    response.sendRedirect("Receituarios?op=gerenciarItens&codigo=" + codigoReceituario);
                    return;
                }

                ItemReceituario itemParaDeletar = RepositorioItemReceituario.ler(itemCodigo);
                if (itemParaDeletar != null) {
                    RepositorioItemReceituario.deletar(itemParaDeletar);
                    request.getSession().setAttribute("msg", "Item de Receituário deletado com sucesso!");
                } else {
                    request.getSession().setAttribute("msg", "Erro: Item de Receituário com código " + itemCodigo + " não encontrado para deleção.");
                }
                response.sendRedirect("Receituarios?op=gerenciarItens&codigo=" + codigoReceituario);
                return;
            }
            default: {
                request.getSession().setAttribute("msg", "Operação POST inválida.");
                response.sendRedirect("Receituarios?op=listar");
                return;
            }
        }
    }

    @Override
    public String getServletInfo() {
        return "Controlador de Receituários";
    }
}