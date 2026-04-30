<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="br.edu.ifpe.recife.model.negocio.Medico"%>
<%@page import="br.edu.ifpe.recife.model.negocio.Consulta"%>
<%@page import="java.util.List"%>
<%@page import="br.edu.ifpe.recife.model.repositorios.RepositorioConsulta"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Dashboard - Sistema Clínica</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body>
        
        <%@include file="menuMedico.jsp" %>
        
        <div class="container mt-4">
            <h1>Página Principal do Médico</h1>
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
            
            
            <p>Olá, Dr(a). <%= medicoLogado != null ? medicoLogado.getNome() : "Visitante" %>. Seja bem-vindo(a) ao painel de controle.</p>
            
            <p>A partir daqui você poderá gerenciar seus pacientes, consultas e exames.</p>
            
            <div class="mt-4">
                <a href="Pacientes?op=listar" class="btn btn-primary">Ver meus Pacientes</a>
                <a href="Medicos?op=exibirPerfil" class="btn btn-secondary">Alterar meus dados</a>
                <a href="Medicos?op=exibirAlterarSenha" class="btn btn-secondary">Alterar minha senha</a>
                <a href="formConsulta.jsp" class="btn btn-secondary">Iniciar uma nova consulta</a>
            </div>
            
            <hr class="my-4">
            <h3>Minhas Próximas Consultas</h3>
            
            <% 
                List<Consulta> consultasDoMedico = (List<Consulta>) request.getAttribute("consultasDoMedico");
                
                if (consultasDoMedico == null && medicoLogado != null) {
                    consultasDoMedico = new java.util.ArrayList<>();
                    List<Consulta> todasConsultas = RepositorioConsulta.lerTudo();
                    for (Consulta cons : todasConsultas) {
                        if (cons.getMedico() != null && cons.getMedico().getCrm() != null && cons.getMedico().getCrm().equals(medicoLogado.getCrm())) {
                            consultasDoMedico.add(cons);
                        }
                    }
                }
            %>

            <table class="table table-striped table-bordered mt-3">
                <thead class="table-dark">
                    <tr>
                        <th>Código</th>
                        <th>Paciente</th>
                        <th>Data/Hora</th>
                        <th>Data/Hora Retorno</th>
                        <th>Observação</th>
                        <th>Ações</th>
                    </tr>
                </thead>
                <tbody>
                    <% 
                        if (consultasDoMedico != null && !consultasDoMedico.isEmpty()) {
                            for (Consulta cons : consultasDoMedico) {
                    %>
                                <tr>
                                    <td><%= cons.getCodigo() %></td>
                                    <td><%= cons.getPaciente() != null ? cons.getPaciente().getNome() : "Paciente Removido" %> (CPF: <%= cons.getPaciente() != null ? cons.getPaciente().getCpf() : "N/A" %>)</td>
                                    <td><%= cons.getDataHora() %></td>
                                    <td><%= cons.getDataHoraVolta() != null ? cons.getDataHoraVolta() : "N/A" %></td>
                                    <td><%= cons.getObservacao() != null ? cons.getObservacao() : "N/A" %></td>
                                    <td>
                                        <a href='Consultas?op=exibirAlteracao&codigo=<%= cons.getCodigo() %>' class="btn btn-warning btn-sm">Alterar</a>
                                        <hr>
                                        <a href='Consultas?op=iniciarAtendimento&codigo=<%= cons.getCodigo() %>' class="btn btn-warning btn-sm">Iniciar consulta</a>
                                    </td>
                                </tr>
                    <%
                            }
                        } else {
                    %>
                            <tr><td colspan="6" class="text-center">Nenhuma consulta agendada para você.</td></tr>
                    <%
                        }
                    %>
                </tbody>
            </table>
            
        </div>
        
    </body>
</html>