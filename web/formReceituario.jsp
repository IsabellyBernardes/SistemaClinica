<%-- 
    Document   : formReceituario
    Created on : Jun 24, 2025, 6:36:16 PM
    Author     : isabe
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Gerenciar Itens do Receituário ${requestScope.receituarioParaItens.codigo}</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body>
        <%@include file="menuMedico.jsp" %>
        <div class="container mt-4">
            <div class="card" style="max-width: 60rem;">
                <div class="card-header">
                    <h3>Gerenciar Itens do Receituário - Código: ${requestScope.receituarioParaItens.codigo}</h3>
                    <p>Observação: ${requestScope.receituarioParaItens.observacao}</p>
                </div>
                <div class="card-body">

                    <c:if test="${not empty sessionScope.msg}">
                        <p class="alert ${sessionScope.msg.startsWith('Erro') ? 'alert-danger' : 'alert-success'}">
                            ${sessionScope.msg}
                        </p>
                        <% session.removeAttribute("msg"); %>
                    </c:if>

                    <h4>Adicionar Novo Item ao Receituário</h4>
                    <form method="post" action="Receituarios">
                        <input type="hidden" name="op" value="adicionarItem"/>
                        <input type="hidden" name="codigoReceituario" value="${requestScope.receituarioParaItens.codigo}"/>
                        
                        <div class="mb-3">
                            <label class="form-label">Medicamento:</label>
                            <select class="form-select" name="itemMedicamentoCodigo" required>
                                <option value="">Selecione um Medicamento</option>
                                <c:forEach var="med" items="${requestScope.listaMedicamentos}">
                                    <option value="${med.codigo}">${med.nome} (${med.dosagem} ${med.tipoDosagem})</option>
                                </c:forEach>
                            </select>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Dosagem (numérico):</label>
                            <input type="number" class="form-control" name="itemDosagem" required/>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Intervalo Entre Doses (horas):</label>
                            <input type="number" class="form-control" name="itemIntervalo" required/>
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
                                <th>Medicamento</th>
                                <th>Dosagem</th>
                                <th>Intervalo</th>
                                <th>Observação</th>
                                <th>Ações</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="item" items="${requestScope.receituarioParaItens.itensReceituario}">
                                <tr>
                                    <td>${item.codigo}</td>
                                    <td>${item.medicamento.nome}</td>
                                    <td>${item.dosagem} ${item.medicamento.tipoDosagem}</td>
                                    <td>${item.intervaloEntreDoses} horas</td>
                                    <td>${item.observacao}</td>
                                    <td>

                                        <form action='Receituarios' method='POST' style='display:inline-block;'>
                                            <input type='hidden' name='op' value='excluirItem'/>
                                            <input type='hidden' name='codigoReceituario' value='${requestScope.receituarioParaItens.codigo}'/>
                                            <input type='hidden' name='itemCodigo' value='${item.codigo}'/>
                                            <button type='submit' class="btn btn-danger btn-sm" onclick="return confirm('Tem certeza que deseja excluir este item?');">Excluir</button>
                                        </form>
                                    </td>
                                </tr>
                            </c:forEach>
                            <c:if test="${empty requestScope.receituarioParaItens.itensReceituario}">
                                <tr><td colspan="6">Nenhum item adicionado a este receituário.</td></tr>
                            </c:if>
                        </tbody>
                    </table>
                    
                    <div class="mt-3">
                        <a href='Receituarios?op=listar' class="btn btn-secondary">Voltar para a Lista de Receituários</a>
                    </div>
                </div>
            </div>
        </div>
    </body>
</html>
