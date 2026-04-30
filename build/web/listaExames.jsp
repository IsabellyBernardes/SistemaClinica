<%-- 
    Document   : listaExames
    Created on : Jun 24, 2025, 7:54:49 PM
    Author     : isabe
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Lista de Exames</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body>
        <div class="container mt-4">
            <h1>Exames Cadastrados</h1>

            <c:if test="${not empty sessionScope.msg}">
                <p class="alert ${sessionScope.msg.startsWith('Erro') ? 'alert-danger' : 'alert-success'}">
                    ${sessionScope.msg}
                </p>
                <% session.removeAttribute("msg"); %>
            </c:if>

            <p><a href='index.html'>Home</a> | <a href='Exames?op=exibirCadastro' class="btn btn-success btn-sm">Novo Exame</a></p>

            <table class="table table-striped table-bordered mt-3">
                <thead class="table-dark">
                    <tr>
                        <th>Código</th>
                        <th>Observação</th>
                        <th>Nº de Itens</th>
                        <th>Ações</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="e" items="${requestScope.listaExames}">
                        <tr>
                            <td>${e.codigo}</td>
                            <td>${e.observacao}</td>
                            <td>${not empty e.itensExame ? e.itensExame.size() : 0}</td>
                            <td>
                                <a href='Exames?op=exibirAlteracao&codigo=${e.codigo}' class="btn btn-warning btn-sm">Alterar</a>
                                | <a href='Exames?op=gerenciarItens&codigo=${e.codigo}' class="btn btn-info btn-sm">Gerenciar Itens</a>
                                | <form action='Exames' method='POST' style='display:inline-block;'>
                                    <input type='hidden' name='op' value='excluir'/>
                                    <input type='hidden' name='codigo' value='${e.codigo}'/>
                                    <button type='submit' class="btn btn-danger btn-sm" onclick="return confirm('Tem certeza que deseja excluir este exame (e seus itens)?');">Excluir</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty requestScope.listaExames}">
                        <tr><td colspan="4">Nenhum exame cadastrado.</td></tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </body>
</html>
