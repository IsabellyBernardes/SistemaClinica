<%-- 
    Document   : gerenciarItensExame
    Created on : Jun 24, 2025, 7:55:37 PM
    Author     : isabe
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Gerenciar Itens do Exame ${requestScope.exameParaItens.codigo}</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body>
        <div class="container mt-4">
            <div class="card" style="max-width: 60rem;">
                <div class="card-header">
                    <h3>Gerenciar Itens do Exame - Código: ${requestScope.exameParaItens.codigo}</h3>
                    <p>Observação: ${requestScope.exameParaItens.observacao}</p>
                </div>
                <div class="card-body">

                    <c:if test="${not empty sessionScope.msg}">
                        <p class="alert ${sessionScope.msg.startsWith('Erro') ? 'alert-danger' : 'alert-success'}">
                            ${sessionScope.msg}
                        </p>
                        <% session.removeAttribute("msg"); %>
                    </c:if>

                    <h4>Adicionar Novo Item ao Exame</h4>
                    <form method="post" action="Exames">
                        <input type="hidden" name="op" value="adicionarItem"/>
                        <input type="hidden" name="codigoExame" value="${requestScope.exameParaItens.codigo}"/>

                        <div class="mb-3">
                            <label class="form-label">Indicador de Exame:</label>
                            <select class="form-select" name="itemIndicadorExameCodigo" required>
                                <option value="">Selecione um Indicador de Exame</option>
                                <c:forEach var="indicador" items="${requestScope.listaIndicadores}">
                                    <option value="${indicador.codigo}">
                                        ${indicador.indicador} (${indicador.descricao})
                                    </option>
                                </c:forEach>
                            </select>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Valor do Indicador:</label>
                            <input type="text" class="form-control" name="valorIndicador" required/>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Observação do Item:</label>
                            <textarea class="form-control" name="itemObservacao"></textarea>
                        </div>
                        <button type="submit" class="btn btn-primary">Adicionar Item</button>
                    </form>

                    <hr>

                    <h4>Itens Existentes</h4>
                    <table class="table table-striped table-bordered mt-3">
                        <thead class="table-dark">
                            <tr>
                                <th>Código Item</th>
                                <th>Indicador</th>
                                <th>Valor</th>
                                <th>Observação</th>
                                <th>Ações</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="item" items="${requestScope.exameParaItens.itensExame}">
                                <tr>
                                    <td>${item.codigo}</td>
                                    <td>${item.indicadorExame.indicador}</td>
                                    <td>${item.valorIndicador}</td>
                                    <td>${item.observacao}</td>
                                    <td>

                                        <form action='Exames' method='POST' style='display:inline-block;'>
                                            <input type='hidden' name='op' value='excluirItem'/>
                                            <input type='hidden' name='codigoExame' value='${requestScope.exameParaItens.codigo}'/>
                                            <input type='hidden' name='itemCodigo' value='${item.codigo}'/>
                                            <button type='submit' class="btn btn-danger btn-sm" onclick="return confirm('Tem certeza que deseja excluir este item?');">Excluir</button>
                                        </form>
                                    </td>
                                </tr>
                            </c:forEach>
                            <c:if test="${empty requestScope.exameParaItens.itensExame}">
                                <tr><td colspan="5">Nenhum item adicionado a este exame.</td></tr>
                            </c:if>
                        </tbody>
                    </table>

                    <div class="mt-3">
                        <a href='Exames?op=listar' class="btn btn-secondary">Voltar para a Lista de Exames</a>
                    </div>
                </div>
            </div>
        </div>
    </body>
</html>