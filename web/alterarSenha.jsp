<%-- 
    Document   : alterarSenha
    Created on : Jun 9, 2025, 1:13:27 PM
    Author     : isabe
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Alterar Senha</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body>
        <%@include file="menuMedico.jsp" %>

        <div class="container mt-4">
            <div class="card" style="max-width: 40rem;">
                <div class="card-header">
                    <h3>Alterar Senha</h3>
                </div>
                <div class="card-body">


                    <c:if test="${not empty sessionScope.msg}">
                        <p class="alert ${sessionScope.msg.startsWith('Erro') ? 'alert-danger' : 'alert-success'}">
                            ${sessionScope.msg}
                        </p>
                        <% session.removeAttribute("msg"); %>
                    </c:if>

                    <form method="post" action="Medicos">
                        <input type="hidden" name="op" value="alterarSenha"/>

                        <input type="hidden" name="crm" value="${sessionScope.medicoLogado.crm}"/>

                        <div class="mb-3">
                            <label for="senhaAtual" class="form-label">Senha Atual</label>
                            <input type="password" class="form-control" name="senhaAtual" id="senhaAtual" required>
                        </div>
                        <div class="mb-3">
                            <label for="novaSenha" class="form-label">Nova Senha</label>
                            <input type="password" class="form-control" name="novaSenha" id="novaSenha" required>
                        </div>
                        <div class="mb-3">
                            <label for="confirmaNovaSenha" class="form-label">Confirme Nova Senha</label>
                            <input type="password" class="form-control" name="confirmaNovaSenha" id="confirmaNovaSenha" required>
                        </div>

                        <button type="submit" class="btn btn-primary">Alterar Senha</button>
                    </form>
                    <div class="mt-3">
                        <a href="indexMedico.jsp">Voltar ao Menu</a>
                    </div>
                </div>
            </div>
        </div>
    </body>
</html>