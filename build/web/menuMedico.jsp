<%-- 
    Document   : menuMedico
    Created on : Jun 9, 2025, 12:26:33 PM
    Author     : isabe
--%>

<%@page import="br.edu.ifpe.recife.model.negocio.Medico"%>
<%
    
    Medico medicoLogado = (Medico) session.getAttribute("medicoLogado");

    if (medicoLogado == null) {
        response.sendRedirect("loginMedico.jsp");
        return; 
    }
%>


<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
  <div class="container-fluid">
    <a class="navbar-brand" href="indexMedico.jsp">Sistema Clínica</a>
    <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
      <span class="navbar-toggler-icon"></span>
    </button>
    <div class="collapse navbar-collapse" id="navbarNav">
      <ul class="navbar-nav me-auto mb-2 mb-lg-0">
        <li class="nav-item">
          <a class="nav-link" href="listaPacientes.jsp">Pacientes</a>
        </li>
      </ul>

      <span class="navbar-text text-white me-3">
        Bem-vindo(a), ${medicoLogado.nome}
      </span>
      <a href="Medicos?op=logout" class="btn btn-outline-light">Sair</a>

    </div>
  </div>
</nav>

<% if(session.getAttribute("msg") != null) { %>
    <div class="alert alert-info m-3" role="alert">
        <%= session.getAttribute("msg") %>
    </div>
    <% session.removeAttribute("msg"); %>
<% } %>