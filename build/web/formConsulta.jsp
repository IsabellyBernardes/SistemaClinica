<%--
    Document   : formConsulta
    Created on : Jun 24, 2025, 6:26:37 PM
    Author     : isabe
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="br.edu.ifpe.recife.model.negocio.Paciente"%>
<%@page import="br.edu.ifpe.recife.model.negocio.Medico"%>
<%@page import="br.edu.ifpe.recife.model.negocio.Consulta"%>
<%@page import="br.edu.ifpe.recife.model.negocio.Prontuario"%>
<%@page import="java.util.List"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>
            <%
                String acaoFormulario = (String) request.getAttribute("acaoFormulario");
                if ("cadastrar".equals(acaoFormulario)) {
                    out.print("Cadastrar Consulta");
                } else if ("atualizar".equals(acaoFormulario)) {
                    out.print("Alterar Consulta");
                } else {
                    out.print("Formulário de Consulta");
                }
            %>
        </title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body>

        <%@include file="menuMedico.jsp" %>
        <div class="container mt-4">
            <div class="card" style="max-width: 50rem;">
                <div class="card-header">
                    <h3>
                       
                        <%
                            if ("cadastrar".equals(acaoFormulario)) {
                                out.print("Agendar Nova Consulta");
                            } else if ("atualizar".equals(acaoFormulario)) {
                                out.print("Alterar Dados da Consulta");
                            } else {
                                out.print("Formulário de Consulta");
                            }
                        %>
                    </h3>
                </div>
                <div class="card-body">

                    
                    <%
                        String msg = (String) session.getAttribute("msg");
                        if (msg != null && !msg.isEmpty()) {
                            String alertClass = msg.startsWith("Erro") ? "alert-danger" : "alert-success";
                    %>
                            <p class="alert <%= alertClass %>">
                                <%= msg %>
                            </p>
                    <%
                            session.removeAttribute("msg"); // Limpa a mensagem após exibir
                        }
                    %>

                    <form method='post' action='Consultas'>
                        <input type='hidden' name='op' value='<%= acaoFormulario %>'/>

                        <div class="mb-3">
                            <label class="form-label">Código da Consulta:</label>

                            <%
                                Consulta consultaEmEdicao = (Consulta) request.getAttribute("consultaEmEdicao");
                                String codigoValue = (consultaEmEdicao != null && consultaEmEdicao.getCodigo() != 0) ? String.valueOf(consultaEmEdicao.getCodigo()) : "";
                                String readonlyAttr = "atualizar".equals(acaoFormulario) ? "readonly" : "";
                            %>
                            <input type='text' class="form-control" name='codigo' value='<%= codigoValue %>' <%= readonlyAttr %> required/>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Paciente:</label>
                            <select class="form-select" name="pacienteCpf" required>
                                <option value="">Selecione um Paciente</option>
                                <%
                                    List<Paciente> listaPacientes = (List<Paciente>) request.getAttribute("listaPacientes");
                                    if (listaPacientes != null) {
                                        for (Paciente p : listaPacientes) {
                                            String selectedAttr = "";
                                          
                                            if (consultaEmEdicao != null && consultaEmEdicao.getPaciente() != null &&
                                                consultaEmEdicao.getPaciente().getCpf() != null && 
                                                consultaEmEdicao.getPaciente().getCpf().equals(p.getCpf())) {
                                                selectedAttr = "selected";
                                            }
                                %>
                                            <option value="<%= p.getCpf() %>" <%= selectedAttr %>>
                                                <%= p.getNome() %> (CPF: <%= p.getCpf() %>)
                                            </option>
                                <%
                                        }
                                    }
                                %>
                            </select>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Médico:</label>
                            <select class="form-select" name="medicoCrm" required>
                                <option value="">Selecione um Médico</option>
                                <%
                                    List<Medico> listaMedicos = (List<Medico>) request.getAttribute("listaMedicos");
                                    if (listaMedicos != null) {
                                        for (Medico m : listaMedicos) {
                                            String selectedAttr = "";
                                           
                                            if (consultaEmEdicao != null && consultaEmEdicao.getMedico() != null &&
                                                consultaEmEdicao.getMedico().getCrm() != null && 
                                                consultaEmEdicao.getMedico().getCrm().equals(m.getCrm())) {
                                                selectedAttr = "selected";
                                            }
                                %>
                                            <option value="<%= m.getCrm() %>" <%= selectedAttr %>>
                                                <%= m.getNome() %> (CRM: <%= m.getCrm() %>) - <%= m.getEspecialidade() %>
                                            </option>
                                <%
                                        }
                                    }
                                %>
                            </select>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Data e Hora:</label>
                            <%
                                String dataHoraValue = (consultaEmEdicao != null && consultaEmEdicao.getDataHora() != null) ? consultaEmEdicao.getDataHora() : "";
                            %>
                            <input type='datetime-local' class="form-control" name='dataHora' value='<%= dataHoraValue %>' required/>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Data e Hora de Retorno (opcional):</label>
                            <%
                                String dataHoraVoltaValue = (consultaEmEdicao != null && consultaEmEdicao.getDataHoraVolta() != null) ? consultaEmEdicao.getDataHoraVolta() : "";
                            %>
                            <input type='datetime-local' class="form-control" name='dataHoraVolta' value='<%= dataHoraVoltaValue %>'/>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Observação da Consulta:</label>
                            <%
                                String observacaoConsultaValue = (consultaEmEdicao != null && consultaEmEdicao.getObservacao() != null) ? consultaEmEdicao.getObservacao() : "";
                            %>
                            <textarea class="form-control" name='observacao'><%= observacaoConsultaValue %></textarea>
                        </div>

                        <hr>
                        <h4>Dados do Prontuário</h4>
                        <p>O prontuário é criado/atualizado junto com a consulta.</p>
                        <div class="mb-3">
                            <label class="form-label">Descrição do Prontuário:</label>
                            <%
                                String descricaoProntuarioValue = (consultaEmEdicao != null && consultaEmEdicao.getProntuario() != null && consultaEmEdicao.getProntuario().getDescricao() != null) ? consultaEmEdicao.getProntuario().getDescricao() : "";
                            %>
                            <textarea class="form-control" name='descricaoProntuario' required><%= descricaoProntuarioValue %></textarea>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Observação do Prontuário:</label>
                            <%
                                String observacaoProntuarioValue = (consultaEmEdicao != null && consultaEmEdicao.getProntuario() != null && consultaEmEdicao.getProntuario().getObservacao() != null) ? consultaEmEdicao.getProntuario().getObservacao() : "";
                            %>
                            <textarea class="form-control" name='observacaoProntuario'><%= observacaoProntuarioValue %></textarea>
                        </div>

                        <button type='submit' class="btn btn-primary">

                            <%
                                if ("cadastrar".equals(acaoFormulario)) {
                                    out.print("Agendar Consulta");
                                } else if ("atualizar".equals(acaoFormulario)) {
                                    out.print("Atualizar Consulta");
                                } else {
                                    out.print("Enviar");
                                }
                            %>
                        </button>
                    </form>
                    <div class="mt-3">
                        <a href='Consultas?op=listar'>Voltar para a Lista de Consultas</a>
                    </div>
                </div>
            </div>
        </div>
    </body>
</html>