<%-- 
    Document   : loginMedico
    Created on : Jun 9, 2025, 12:38:01 PM
    Author     : isabe
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Login - Sistema Clínica</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body class="bg-light">
        <div class="container d-flex justify-content-center align-items-center" style="height: 100vh;">
            <div class="card shadow-sm" style="width: 24rem;">
                <div class="card-body p-4">
                    <h3 class="card-title text-center mb-4">Login do Médico</h3>
                    
                    <form method="post" action="Medicos">
                        <input type="hidden" name="op" value="login"/>
                        
                        <div class="mb-3">
                            <label for="crm" class="form-label">CRM</label>
                            <input type="text" class="form-control" id="crm" name="crm" required>
                        </div>
                        <div class="mb-3">
                            <label for="senha" class="form-label">Senha</label>
                            <input type="password" class="form-control" id="senha" name="senha" required>
                        </div>
                        
                        <div class="d-grid gap-2">
                            <button type="submit" class="btn btn-primary">Entrar</button>
                        </div>
                    </form>
                    
                    <div class="text-center mt-3">
                        <a href="CadastroMedico.jsp">Não tem conta? Cadastre-se</a>
                    </div>

                    <% if(session.getAttribute("msg") != null) { %>
                        <div class="alert alert-warning text-center mt-3" role="alert">
                            <%= session.getAttribute("msg") %>
                        </div>
                        <% session.removeAttribute("msg"); %>
                    <% } %>
                </div>
            </div>
        </div>
    </body>
</html>
