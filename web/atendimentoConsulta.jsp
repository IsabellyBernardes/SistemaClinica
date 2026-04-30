<%--
    Document   : atendimentoConsulta
    Created on : Jul 6, 2025
    Author     : isabe
    Purpose    : Página de Atendimento de Consulta para o Médico
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="br.edu.ifpe.recife.model.negocio.Consulta"%>
<%@page import="br.edu.ifpe.recife.model.negocio.Paciente"%>
<%@page import="br.edu.ifpe.recife.model.negocio.Medico"%>
<%@page import="br.edu.ifpe.recife.model.negocio.Prontuario"%>
<%@page import="br.edu.ifpe.recife.model.negocio.Receituario"%>
<%@page import="br.edu.ifpe.recife.model.negocio.Exame"%>
<%@page import="br.edu.ifpe.recife.model.negocio.ItemReceituario"%>
<%@page import="br.edu.ifpe.recife.model.negocio.ItemExame"%>
<%@page import="br.edu.ifpe.recife.model.negocio.Medicamento"%>
<%@page import="br.edu.ifpe.recife.model.negocio.IndicadorExame"%>
<%@page import="java.util.List"%>
<%@page import="java.util.ArrayList"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Atendimento - Consulta <%
                Consulta titleConsulta = (Consulta)request.getAttribute("consultaAtual");
                if (titleConsulta != null) {
                    out.print(titleConsulta.getCodigo());
                } else {
                    out.print("N/A");
                }
            %></title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <style>
            .card-details p { margin-bottom: 5px; }
            .action-section { margin-top: 30px; padding-top: 20px; border-top: 1px solid #eee; }
        </style>
    </head>
    <body>
        <%@include file="menuMedico.jsp" %>
        
        <div class="container mt-4">
            <h1>Atendimento da Consulta #<%
                if (titleConsulta != null) {
                    out.print(titleConsulta.getCodigo());
                } else {
                    out.print("Erro");
                }
            %></h1>
            <hr>

            <%
                String msg = (String) session.getAttribute("msg");
                if (msg != null && !msg.isEmpty()) {
                    String alertClass = msg.startsWith("Erro") ? "alert-danger" : "alert-success";
            %>
                    <p class="alert <%= alertClass %>">
                        <%= msg %>
                    </p>
            <%
                    session.removeAttribute("msg");
                }
            %>

            <%

                Consulta consultaAtual = (Consulta) request.getAttribute("consultaAtual");
                Paciente pacienteAtual = (Paciente) request.getAttribute("pacienteAtual");
                Medico medicoAtual = (Medico) request.getAttribute("medicoAtual");
                Prontuario prontuarioAtual = (Prontuario) request.getAttribute("prontuarioAtual");
                List<Medicamento> listaMedicamentos = (List<Medicamento>) request.getAttribute("listaMedicamentos");
                List<IndicadorExame> listaIndicadoresExame = (List<IndicadorExame>) request.getAttribute("listaIndicadoresExame");

                Receituario receituarioExistente = null;
                Exame exameExistente = null;

                if (prontuarioAtual != null) {
                    receituarioExistente = prontuarioAtual.getReceituario();
                    exameExistente = prontuarioAtual.getExame();
                }

                if (consultaAtual == null || pacienteAtual == null || medicoAtual == null) {
                    out.println("<p class='alert alert-danger'>Erro: Dados da consulta incompletos ou não encontrados.</p>");
                } else {
            %>
            <div class="row">
                <div class="col-md-6">
                    <div class="card mb-3">
                        <div class="card-header bg-info text-white">
                            <h4>Dados da Consulta</h4>
                        </div>
                        <div class="card-body card-details">
                            <p><strong>Código:</strong> <%= consultaAtual.getCodigo() %></p>
                            <p><strong>Data e Hora:</strong> <%= consultaAtual.getDataHora() %></p>
                            <p><strong>Retorno:</strong> <%= consultaAtual.getDataHoraVolta() != null && !consultaAtual.getDataHoraVolta().isEmpty() ? consultaAtual.getDataHoraVolta() : "Não agendado" %></p>
                            <p><strong>Observação:</strong> <%= consultaAtual.getObservacao() != null && !consultaAtual.getObservacao().isEmpty() ? consultaAtual.getObservacao() : "N/A" %></p>
                        </div>
                    </div>
                </div>
                <div class="col-md-6">
                    <div class="card mb-3">
                        <div class="card-header bg-primary text-white">
                            <h4>Dados do Paciente</h4>
                        </div>
                        <div class="card-body card-details">
                            <p><strong>Nome:</strong> <%= pacienteAtual.getNome() %></p>
                            <p><strong>CPF:</strong> <%= pacienteAtual.getCpf() %></p>
                            <p><strong>Endereço:</strong> <%= pacienteAtual.getEndereco() %></p>
                            <p><strong>Contato:</strong> <%= pacienteAtual.getContato() %></p>
                            <p><strong>Plano de Saúde:</strong> <%= pacienteAtual.getPlanoSaude() %></p>
                        </div>
                    </div>
                    <div class="card mb-3">
                        <div class="card-header bg-success text-white">
                            <h4>Dados do Médico</h4>
                        </div>
                        <div class="card-body card-details">
                            <p><strong>Nome:</strong> <%= medicoAtual.getNome() %></p>
                            <p><strong>CRM:</strong> <%= medicoAtual.getCrm() %></p>
                            <p><strong>Especialidade:</strong> <%= medicoAtual.getEspecialidade() %></p>
                        </div>
                    </div>
                </div>
            </div>

            <div class="card mb-4">
                <div class="card-header bg-secondary text-white">
                    <h4>Prontuário</h4>
                </div>
                <div class="card-body card-details">
                    <% if (prontuarioAtual != null) { %>
                        <p><strong>Descrição:</strong> <%= prontuarioAtual.getDescricao() %></p>
                        <p><strong>Observação:</strong> <%= prontuarioAtual.getObservacao() != null && !prontuarioAtual.getObservacao().isEmpty() ? prontuarioAtual.getObservacao() : "N/A" %></p>
                        
                        <% if (receituarioExistente != null) { %>
                            <hr>
                            <h5>Receituário Existente (<%= receituarioExistente.getCodigo() %>)</h5>
                            <p>Observação: <%= receituarioExistente.getObservacao() %></p>
                            <h6>Itens do Receituário:</h6>
                            <table class="table table-sm table-bordered">
                                <thead><tr><th>Cód. Medicamento</th><th>Medicamento</th><th>Dosagem</th><th>Intervalo</th><th>Ações</th></tr></thead>
                                <tbody>
                                    <% if (receituarioExistente.getItensReceituario() != null) {
                                        for (ItemReceituario item : receituarioExistente.getItensReceituario()) { %>
                                            <tr>
                                                <td><%= item.getMedicamento() != null ? item.getMedicamento().getCodigo() : "N/A" %></td> 
                                                <td><%= item.getMedicamento() != null ? item.getMedicamento().getNome() : "N/A" %></td>
                                                <td><%= item.getDosagem() %> <%= item.getMedicamento() != null ? item.getMedicamento().getTipoDosagem() : "" %></td>
                                                <td><%= item.getIntervaloEntreDoses() %>h</td>
                                                <td><a href='Receituarios?op=gerenciarItens&codigo=<%= receituarioExistente.getCodigo() %>' class="btn btn-info btn-sm">Gerenciar Itens</a></td>
                                            </tr>
                                        <% }
                                    } else { %>
                                            <tr><td colspan="5">Nenhum item neste receituário.</td></tr>
                                    <% } %>
                                </tbody>
                            </table>
                        <% } else { %>
                            <p class='alert alert-info'>Não há receituário cadastrado para este prontuário.</p>
                        <% } %>

                        <% if (exameExistente != null) { %>
                            <hr>
                            <h5>Exame Existente (<%= exameExistente.getCodigo() %>)</h5>
                            <p>Observação: <%= exameExistente.getObservacao() %></p>
                            <h6>Itens do Exame:</h6>
                            <table class="table table-sm table-bordered">
                                <thead><tr><th>Cód. Indicador</th><th>Indicador</th><th>Ações</th></tr></thead>
                                <tbody>
                                    <% if (exameExistente.getItensExame() != null) {
                                        for (ItemExame item : exameExistente.getItensExame()) { %>
                                            <tr>
                                                <td><%= item.getIndicadorExame() != null ? item.getIndicadorExame().getCodigo() : "N/A" %></td> 
                                                <td><%= item.getIndicadorExame() != null ? item.getIndicadorExame().getIndicador() : "N/A" %></td>
                                                
                                                <td><a href='Exames?op=gerenciarItens&codigo=<%= exameExistente.getCodigo() %>' class="btn btn-info btn-sm">Gerenciar Itens</a></td>
                                            </tr>
                                        <% }
                                    } else { %>
                                            <tr><td colspan="4">Nenhum item neste exame.</td></tr>
                                    <% } %>
                                </tbody>
                            </table>
                        <% } else { %>
                            <p class='alert alert-info'>Não há exame cadastrado para este prontuário.</p>
                        <% } %>

                    <% } else { %>
                        <p class='alert alert-warning'>Prontuário não cadastrado para esta consulta.</p>
                        <a href='Consultas?op=exibirAlteracao&codigo=<%= consultaAtual.getCodigo() %>' class="btn btn-sm btn-outline-secondary">Cadastrar/Editar Prontuário (na tela de edição da Consulta)</a>
                    <% } %>
                </div>
            </div>

            <hr class="my-4">
            <h3>Registrar Receituário e Exame</h3>
            

            <div class="card mb-4">
                <div class="card-header">
                    <h4>Registrar Receituário</h4>
                </div>
                <div class="card-body">
                    <% if (prontuarioAtual != null) { %>
                    <form method="post" action="Receituarios">
                        <input type="hidden" name="op" value="cadastrar"/>
                        <input type="hidden" name="codigoProntuario" value="<%= consultaAtual.getCodigo() %>"/>
                        <div class="mb-3">
                            <label class="form-label">Código do Receituário (se for novo):</label>
                            <input type='text' class="form-control" name='codigo' value='<%= receituarioExistente != null ? receituarioExistente.getCodigo() : "" %>' <%= receituarioExistente != null ? "readonly" : "" %>/>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Observação do Receituário:</label>
                            <textarea class="form-control" name='observacaoReceituario'><%= receituarioExistente != null ? receituarioExistente.getObservacao() : "" %></textarea>
                        </div>
                        <hr>
                        <h5>Novo Item do Receituário:</h5>
                        <div class="mb-3">
                            <label class="form-label">Medicamento:</label>
                            <select class="form-select" name="itemMedicamentoCodigo" required>
                                <option value="">Selecione um Medicamento</option>
                                <% List<Medicamento> medList = (List<Medicamento>) request.getAttribute("listaMedicamentos");
                                if (medList != null) {
                                    for (Medicamento med : medList) { %>
                                        <option value="<%= med.getCodigo() %>">
                                            <%= med.getNome() %> (<%= med.getDosagem() %> <%= med.getTipoDosagem() %>)
                                        </option>
                                    <% }
                                } %>
                            </select>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Dosagem (mg):</label>
                            <input type='number' class="form-control" name='itemDosagem' required/>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Intervalo (horas):</label>
                            <input type='number' class="form-control" name='itemIntervalo' required/>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Observação do Item:</label>
                            <textarea class="form-control" name='itemObservacao'></textarea>
                        </div>
                        <button type="submit" class="btn btn-success">Adicionar Item ao Receituário</button>
                    </form>
                    <% } else { %>
                        <p class="alert alert-secondary">Não é possível registrar receituário sem prontuário.</p>
                    <% } %>
                </div>
            </div>

            <div class="card mb-4">
                <div class="card-header">
                    <h4>Registrar Exame</h4>
                </div>
                <div class="card-body">
                    <% if (prontuarioAtual != null) { %>
                    <form method="post" action="Exames">
                        <input type="hidden" name="op" value="cadastrar"/>
                        <input type="hidden" name="codigoProntuario" value="<%= consultaAtual.getCodigo() %>"/>
                        <div class="mb-3">
                            <label class="form-label">Código do Exame (se for novo):</label>
                            <input type='text' class="form-control" name='codigo' value='<%= exameExistente != null ? exameExistente.getCodigo() : "" %>' <%= exameExistente != null ? "readonly" : "" %>/>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Observação do Exame:</label>
                            <textarea class="form-control" name='observacaoExame'><%= exameExistente != null ? exameExistente.getObservacao() : "" %></textarea>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Tipos de Exame (Selecione um ou mais):</label>
                            <select class="form-select" name="itemIndicadorExameCodigo" multiple required size="5">
                                <% List<IndicadorExame> indList = (List<IndicadorExame>) request.getAttribute("listaIndicadoresExame");
                                if (indList != null) {
                                    for (IndicadorExame ind : indList) { %>
                                        <option value="<%= ind.getCodigo() %>">
                                            <%= ind.getIndicador() %> (<%= ind.getDescricao() %>)
                                        </option>
                                    <% }
                                } %>
                            </select>
                        </div>
                        <button type="submit" class="btn btn-success">Adicionar Item ao Exame</button>
                    </form>
                    <% } else { %>
                        <p class="alert alert-secondary">Não é possível registrar exame sem prontuário.</p>
                    <% } %>
                </div>
            </div>

            <div class="mt-4">
                <a href='indexMedico.jsp' class="btn btn-info">Voltar ao Painel do Médico</a>
            </div>

            <% } %>
        </div>
    </body>
</html>