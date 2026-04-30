<%-- 
    Document   : listaPacientes
    Created on : Jun 9, 2025, 2:19:01 PM
    Author     : isabe
--%>
<%@taglib prefix="ifpeTag" uri="http://ifpe.edu.br/recife/tags" %>
<%@page import="br.edu.ifpe.recife.model.negocio.Paciente"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Lista de Pacientes</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <%@include file="menuMedico.jsp" %>
    <div class="container mt-4">
        <h1>Pacientes Cadastrados</h1>
        <hr>
        <a href="cadastroPaciente.jsp" class="btn btn-success mb-3">Novo Paciente</a>
        
       <ifpeTag:carrega entidade="paciente" var="pacientes" escopo="page"/>
        
        <table class="table table-striped table-bordered">
            <thead class="table-dark">
                <tr>
                    <th>CPF</th>
                    <th>Nome</th>
                    <th>Contato</th>
                    <th>Plano de Saúde</th>
                    <th>Ações</th>
                </tr>
            </thead>
            <tbody>
                <%
                     List<Paciente> listaDePacientes = (List<Paciente>) pageContext.getAttribute("pacientes", PageContext.PAGE_SCOPE);
                    if (listaDePacientes != null) {
                        for (Paciente p : listaDePacientes) {
                %>
                            <tr>
                                <td><%= p.getCpf() %></td>
                                <td><%= p.getNome() %></td>
                                <td><%= p.getContato() %></td>
                                <td><%= p.getPlanoSaude() %></td>
                                <td>
                                    <a href="Pacientes?op=exibirAlteracao&cpf=<%= p.getCpf() %>" class="btn btn-sm btn-primary">Alterar</a>
                                    <a href="Pacientes?op=excluir&cpf=<%= p.getCpf() %>" class="btn btn-sm btn-danger" onclick="return confirm('Tem certeza que deseja excluir?')">Excluir</a>
                                </td>
                            </tr>
                <%
                        } 
                    }
                %>
            </tbody>
        </table>
    </div>
</body>
</html>
