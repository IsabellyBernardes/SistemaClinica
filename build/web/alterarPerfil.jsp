<%-- 
    Document   : alterarPerfil
    Created on : Jun 9, 2025, 1:05:13 PM
    Author     : isabe
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Alterar Perfil</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body>
        <%@include file="menuMedico.jsp" %>
        
         <div class="container mt-4">
            <div class="card" style="max-width: 40rem;">
                <div class="card-header">
                    <h3>Alterar Dados do Perfil</h3>
                </div>
                <div class="card-body">

                    <c:if test="${not empty sessionScope.msg}">
                        <p class="alert ${sessionScope.msg.startsWith('Erro') ? 'alert-danger' : 'alert-success'}">
                            ${sessionScope.msg}
                        </p>
                        <% session.removeAttribute("msg"); %>
                    </c:if>

                    <form method="post" action="Medicos">
                        <input type="hidden" name="op" value="alterarPerfil"/>

                        <input type="hidden" name="crm" value="${sessionScope.medicoLogado.crm}"/>

                        <div class="mb-3">
                            <label class="form-label">Nome Completo</label>
                            <input type="text" class="form-control" name="nome" value="${medico.nome}" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Especialidade</label>
                            <input type="text" class="form-control" name="especialidade" value="${medico.especialidade}" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Contato (Telefone)</label>
                            <input type="text" class="form-control" name="contato" value="${medico.contato}" required>
                        </div>

                        <hr>

                        <div class="mb-3 bg-light p-3 border rounded">
                            <label for="senhaAtual" class="form-label fw-bold">Confirme sua senha atual para salvar</label>
                            <input type="password" class="form-control" name="senhaAtual" id="senhaAtual" required>
                        </div>

                        <button type="submit" class="btn btn-primary">Salvar Alterações</button>
                    </form>
                    <div class="mt-3">
                        <p><a href="Medicos?op=exibirAlterarSenha">Alterar Senha</a></p>
                        <p><a href="indexMedico.jsp">Voltar ao Menu</a></p>
                    </div>
                </div>
            </div>
        </div>
    </body>
</html>