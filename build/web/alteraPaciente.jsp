<%-- 
    Document   : alteraPaciente
    Created on : Jun 9, 2025, 2:20:21 PM
    Author     : isabe
--%>

<%@page import="br.edu.ifpe.recife.model.negocio.Paciente"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Alterar Paciente</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <%@include file="menuMedico.jsp" %>
    <% Paciente paciente = (Paciente)request.getAttribute("paciente"); %>
    <div class="container mt-4">
        <div class="card" style="max-width: 40rem;">
            <div class="card-header"><h3>Alterar Dados do Paciente</h3></div>
            <div class="card-body">
                <form method="post" action="Pacientes">
                    <input type="hidden" name="op" value="alterar"/>
                    <div class="mb-3">
                        <label class="form-label">CPF</label>
                        <input type="text" class="form-control" name="cpf" value="<%= paciente.getCpf() %>" readonly>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Nome</label>
                        <input type="text" class="form-control" name="nome" value="<%= paciente.getNome() %>" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Endereço</label>
                        <input type="text" class="form-control" name="endereco" value="<%= paciente.getEndereco() %>" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Contato</label>
                        <input type="text" class="form-control" name="contato" value="<%= paciente.getContato() %>" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Plano de Saúde</label>
                        <input type="text" class="form-control" name="plano" value="<%= paciente.getPlanoSaude() %>" required>
                    </div>
                    <button type="submit" class="btn btn-primary">Salvar Alterações</button>
                    <a href="Pacientes?op=listar" class="btn btn-secondary">Cancelar</a>
                </form>
            </div>
        </div>
    </div>
</body>
</html>
