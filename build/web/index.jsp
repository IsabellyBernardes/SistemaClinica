<%--
    Document   : home
    Created on : Jul 6, 2025, 3:44:36 PM
    Author     : isabe
    Purpose    : Página inicial com formulário de agendamento de consulta (Atendente)
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="br.edu.ifpe.recife.model.negocio.Paciente"%>
<%@page import="br.edu.ifpe.recife.model.negocio.Medico"%>
<%@page import="java.util.List"%>

<!DOCTYPE html>
<html lang="pt-br">
    <head>
        <title>Sistema Clínica</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <style>
            body {
                background-color: #f8f9fa; 
                display: flex;
                flex-direction: column; 
                justify-content: center;
                align-items: center;
                min-height: 100vh; 
                margin: 0;
            }
            .welcome-card {
                background-color: #ffffff;
                padding: 40px;
                border-radius: 10px;
                box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
                text-align: center;
                max-width: 600px;
                width: 90%;
                margin-bottom: 30px; 
            }
            .welcome-card h1 {
                color: #007bff; 
                margin-bottom: 20px;
            }
            .welcome-card p {
                color: #6c757d;
            }
            .welcome-card .btn {
                margin-top: 20px;
            }
            .consult-form-card {
                background-color: #ffffff;
                padding: 30px;
                border-radius: 10px;
                box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
                max-width: 700px; 
                width: 90%;
                text-align: left; 
                margin-bottom: 30px; 
            }
            .action-buttons-row { 
                text-align: center;
                margin-top: -15px; 
                margin-bottom: 30px;
            }
        </style>
    </head>
    <body>

        <div class="welcome-card">
            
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

            <h1 class="display-5">Bem-vindo ao Sistema Clínica</h1>
            <p class="lead">Gerencie suas consultas, pacientes e exames de forma eficiente.</p>
            <hr class="my-4">
            <p>Acesse a área restrita para começar.</p>
            <a class="btn btn-primary btn-lg" href="Medicos?op=exibirLogin" role="button">
                Acessar Área do Médico
            </a>
        </div>

        <div class="consult-form-card">
            <h3 class="card-title text-center mb-4">Agendar Nova Consulta (Atendente)</h3>
            <form method='post' action='Consultas'>
                <input type='hidden' name='op' value='cadastrar'/>

                <%
                    String codigoValue = "";
                    String dataHoraValue = "";
                    String dataHoraVoltaValue = "";
                    String observacaoConsultaValue = "";
                    String pacienteCpfValue = "";
                    String medicoCrmValue = "";

                    if ("POST".equalsIgnoreCase(request.getMethod())) {
                        codigoValue = request.getParameter("codigo") != null ? request.getParameter("codigo") : "";
                        dataHoraValue = request.getParameter("dataHora") != null ? request.getParameter("dataHora") : "";
                        dataHoraVoltaValue = request.getParameter("dataHoraVolta") != null ? request.getParameter("dataHoraVolta") : "";
                        observacaoConsultaValue = request.getParameter("observacao") != null ? request.getParameter("observacao") : "";
                        pacienteCpfValue = request.getParameter("pacienteCpf") != null ? request.getParameter("pacienteCpf") : "";
                        medicoCrmValue = request.getParameter("medicoCrm") != null ? request.getParameter("medicoCrm") : "";
                    }
                %>

                <div class="mb-3">
                    <label class="form-label">Código da Consulta:</label>
                    <input type='text' class="form-control" name='codigo' value='<%= codigoValue %>' required/>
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
                                    if (p.getCpf() != null && p.getCpf().equals(pacienteCpfValue)) {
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
                                    if (m.getCrm() != null && m.getCrm().equals(medicoCrmValue)) {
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
                    <input type='datetime-local' class="form-control" name='dataHora' value='<%= dataHoraValue %>' required/>
                </div>
                <div class="mb-3">
                    <label class="form-label">Data e Hora de Retorno (opcional):</label>
                    <input type='datetime-local' class="form-control" name='dataHoraVolta' value='<%= dataHoraVoltaValue %>'/>
                </div>
                <div class="mb-3">
                    <label class="form-label">Observação da Consulta:</label>
                    <textarea class="form-control" name='observacao'><%= observacaoConsultaValue %></textarea>
                </div>

                <div class="d-grid gap-2">
                    <button type='submit' class="btn btn-success">Agendar Consulta</button>
                </div>
            </form>
        </div>

        <div class="action-buttons-row">
            <p>Paciente não encontrado? <a href="Pacientes?op=exibirCadastro" class="btn btn-info btn-sm">Cadastrar Novo Paciente</a></p>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>