<%-- 
    Document   : listaReceituarios
    Created on : Jun 24, 2025, 6:37:20 PM
    Author     : isabe
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Lista de Receituários</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body>
        <%@include file="menuMedico.jsp" %>
        <div class="container mt-4">
            <h1>Receituários Cadastrados</h1>

            <c:if test="${not empty sessionScope.msg}">
                <p class="alert ${sessionScope.msg.startsWith('Erro') ? 'alert-danger' : 'alert-success'}">
                    ${sessionScope.msg}
                </p>
                <% session.removeAttribute("msg"); %>
            </c:if>

            <p><a href='index.html'>Home</a> | <a href='Receituarios?op=exibirCadastro' class="btn btn-success btn-sm">Novo Receituário</a></p>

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
                    <c:forEach var="r" items="${requestScope.listaReceituarios}">
                        <tr>
                            <td>${r.codigo}</td>
                            <td>${r.observacao}</td>
                            <td>${not empty r.itensReceituario ? r.itensReceituario.size() : 0}</td>
                            <td>
                                <a href='Receituarios?op=exibirAlteracao&codigo=${r.codigo}' class="btn btn-warning btn-sm">Alterar</a>
                                <a href='Receituarios?op=gerenciarItens&codigo=${r.codigo}' class="btn btn-info btn-sm">Gerenciar Itens</a>
                                <form action='Receituarios' method='POST' style='display:inline-block;'>
                                    <input type='hidden' name='op' value='excluir'/>
                                    <input type='hidden' name='codigo' value='${r.codigo}'/>
                                    <button type='submit' class="btn btn-danger btn-sm" onclick="return confirm('Tem certeza que deseja excluir este receituário (e seus itens)?');">Excluir</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty requestScope.listaReceituarios}">
                        <tr><td colspan="4">Nenhum receituário cadastrado.</td></tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </body>
</html>
