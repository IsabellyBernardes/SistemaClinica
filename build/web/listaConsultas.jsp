<%-- 
    Document   : formConsulta
    Created on : Jun 24, 2025, 6:26:37 PM
    Author     : isabe
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="br.edu.ifpe.recife.model.negocio.Consulta"%>
<%@page import="java.util.List"%>
<%@page import="br.edu.ifpe.recife.model.negocio.Paciente"%>
<%@page import="br.edu.ifpe.recife.model.negocio.Medico"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Lista de Consultas</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body>
        <%@include file="menuMedico.jsp" %>
        <div class="container mt-4">
            <h1>Consultas Agendadas</h1>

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

            <p><a href='Index'>Home</a> | <a href='Consultas?op=exibirCadastro' class="btn btn-success btn-sm">Agendar Nova Consulta</a></p>

            <table class="table table-striped table-bordered mt-3">
                <thead class="table-dark">
                    <tr>
                        <th>Código</th>
                        <th>Paciente</th>
                        <th>Médico</th>
                        <th>Data/Hora</th>
                        <th>Data/Hora Retorno</th>
                        <th>Ações</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                     
                        List<Consulta> listaConsultas = (List<Consulta>) request.getAttribute("listaConsultas");

                        if (listaConsultas != null && !listaConsultas.isEmpty()) {

                            for (Consulta c : listaConsultas) {
                    %>
                                <tr>
                                    <td><%= c.getCodigo() %></td>
                                    <td><%= c.getPaciente().getNome() %> (CPF: <%= c.getPaciente().getCpf() %>)</td>
                                    <td><%= c.getMedico().getNome() %> (CRM: <%= c.getMedico().getCrm() %>)</td>
                                    <td><%= c.getDataHora() %></td>
                                    <td><%= c.getDataHoraVolta() %></td>
                                    <td>
                                        <a href='Consultas?op=exibirAlteracao&codigo=<%= c.getCodigo() %>' class="btn btn-warning btn-sm">Alterar</a>
                                        <form action='Consultas' method='POST' style='display:inline-block;'>
                                            <input type='hidden' name='op' value='excluir'/>
                                            <input type='hidden' name='codigo' value='<%= c.getCodigo() %>'/>
                                            <button type='submit' class="btn btn-danger btn-sm" onclick="return confirm('Tem certeza que deseja excluir esta consulta?');">Excluir</button>
                                        </form>
                                    </td>
                                </tr>
                    <%
                            }
                        } else {
                    %>
                            <tr><td colspan="6" class="text-center">Nenhuma consulta agendada.</td></tr>
                    <%
                        }
                    %>
                </tbody>
            </table>
        </div>
    </body>
</html>