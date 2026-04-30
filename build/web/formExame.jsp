<%-- 
    Document   : formExame
    Created on : Jun 24, 2025, 7:54:30 PM
    Author     : isabe
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>
            <c:choose>
                <c:when test="${requestScope.acaoFormulario == 'cadastrar'}">Cadastrar Exame</c:when>
                <c:when test="${requestScope.acaoFormulario == 'atualizar'}">Alterar Exame</c:when>
                <c:otherwise>Formulário de Exame</c:otherwise>
            </c:choose>
        </title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body>
        <div class="container mt-4">
            <div class="card" style="max-width: 40rem;">
                <div class="card-header">
                    <h3>
                        <c:choose>
                            <c:when test="${requestScope.acaoFormulario == 'cadastrar'}">Cadastrar Novo Exame</c:when>
                            <c:when test="${requestScope.acaoFormulario == 'atualizar'}">Alterar Dados do Exame</c:when>
                            <c:otherwise>Formulário de Exame</c:otherwise>
                        </c:choose>
                    </h3>
                </div>
                <div class="card-body">

                    <c:if test="${not empty sessionScope.msg}">
                        <p class="alert ${sessionScope.msg.startsWith('Erro') ? 'alert-danger' : 'alert-success'}">
                            ${sessionScope.msg}
                        </p>
                        <% session.removeAttribute("msg"); %>
                    </c:if>

                    <form method='post' action='Exames'>
                        <input type='hidden' name='op' value='${requestScope.acaoFormulario}'/>

                        <div class="mb-3">
                            <label class="form-label">Código do Exame:</label>
                            <c:choose>
                                <c:when test="${requestScope.acaoFormulario == 'atualizar'}">
                                    <input type='text' class="form-control" name='codigo' value='${requestScope.exameEmEdicao.codigo}' readonly required/>
                                </c:when>
                                <c:otherwise>
                                    <input type='text' class="form-control" name='codigo' value='${requestScope.exameEmEdicao.codigo}' required/>
                                </c:otherwise>
                            </c:choose>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Observação do Exame:</label>
                            <textarea class="form-control" name='observacaoExame'>${requestScope.exameEmEdicao.observacao}</textarea>
                        </div>

                        <button type='submit' class="btn btn-primary">
                            <c:choose>
                                <c:when test="${requestScope.acaoFormulario == 'cadastrar'}">Salvar Exame</c:when>
                                <c:when test="${requestScope.acaoFormulario == 'atualizar'}">Atualizar Exame</c:when>
                                <c:otherwise>Enviar</c:otherwise>
                            </c:choose>
                        </button>
                    </form>
                    <div class="mt-3">
                        <a href='Exames?op=listar'>Voltar para a Lista de Exames</a>
                    </div>
                </div>
            </div>
        </div>
    </body>
</html>
