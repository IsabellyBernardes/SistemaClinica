<%-- 
    Document   : listaIndicadorExame
    Created on : Jun 24, 2025, 6:22:40 PM
    Author     : isabe
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Lista de Indicadores de Exame</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body>
        <div class="container mt-4">
            <h1>Indicadores de Exame Cadastrados</h1>

            <c:if test="${not empty sessionScope.msg}">
                <p class="alert ${sessionScope.msg.startsWith('Erro') ? 'alert-danger' : 'alert-success'}">
                    ${sessionScope.msg}
                </p>
                <% session.removeAttribute("msg"); %>
            </c:if>

            <p><a href='index.html'>Home</a> | <a href='IndicadoresExame?op=exibirCadastro' class="btn btn-success btn-sm">Novo Indicador</a></p>

            <table class="table table-striped table-bordered mt-3">
                <thead class="table-dark">
                    <tr>
                        <th>Código</th>
                        <th>Nome do Indicador</th>
                        <th>Valor Mínimo</th>
                        <th>Valor Máximo</th>
                        <th>Ações</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="i" items="${requestScope.listaIndicadores}">
                        <tr>
                            <td>${i.codigo}</td>
                            <td>${i.indicador}</td>
                            <td>${i.minValorReferencia}</td>
                            <td>${i.maxValorReferencia}</td>
                            <td>
                                <a href='IndicadoresExame?op=exibirAlteracao&codigo=${i.codigo}' class="btn btn-warning btn-sm">Alterar</a>
                                <form action='IndicadoresExame' method='POST' style='display:inline-block;'>
                                    <input type='hidden' name='op' value='excluir'/>
                                    <input type='hidden' name='codigo' value='${i.codigo}'/>
                                    <button type='submit' class="btn btn-danger btn-sm" onclick="return confirm('Tem certeza que deseja excluir ${i.indicador}?');">Excluir</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty requestScope.listaIndicadores}">
                        <tr><td colspan="5">Nenhum indicador de exame cadastrado.</td></tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </body>
</html>