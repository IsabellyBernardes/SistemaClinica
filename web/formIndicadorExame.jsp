<%-- 
    Document   : formIndicadorExame
    Created on : Jun 24, 2025, 6:20:05 PM
    Author     : isabe
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>
            <c:choose>
                <c:when test="${requestScope.acaoFormulario == 'cadastrar'}">Cadastrar Indicador de Exame</c:when>
                <c:when test="${requestScope.acaoFormulario == 'atualizar'}">Alterar Indicador de Exame</c:when>
                <c:otherwise>Formulário de Indicador de Exame</c:otherwise>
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
                            <c:when test="${requestScope.acaoFormulario == 'cadastrar'}">Cadastrar Novo Indicador de Exame</c:when>
                            <c:when test="${requestScope.acaoFormulario == 'atualizar'}">Alterar Dados do Indicador de Exame</c:when>
                            <c:otherwise>Formulário de Indicador de Exame</c:otherwise>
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

                    <form method='post' action='IndicadoresExame'>
                        <input type='hidden' name='op' value='${requestScope.acaoFormulario}'/>

                        <div class="mb-3">
                            <label class="form-label">Código:</label>
                            <c:choose>
                                <c:when test="${requestScope.acaoFormulario == 'atualizar'}">
                                    <input type='text' class="form-control" name='codigo' value='${requestScope.indicadorEmEdicao.codigo}' readonly required/>
                                </c:when>
                                <c:otherwise>
                                    <input type='text' class="form-control" name='codigo' value='${requestScope.indicadorEmEdicao.codigo}' required/>
                                </c:otherwise>
                            </c:choose>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Nome do Indicador:</label>
                            <input type='text' class="form-control" name='indicador' value='${requestScope.indicadorEmEdicao.indicador}' required/>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Descrição:</label>
                            <textarea class="form-control" name='descricao' required>${requestScope.indicadorEmEdicao.descricao}</textarea>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Valor Mínimo:</label>
                            <input type='text' class="form-control" name='minValor' value='${requestScope.indicadorEmEdicao.minValorReferencia}' required/>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Valor Máximo:</label>
                            <input type='text' class="form-control" name='maxValor' value='${requestScope.indicadorEmEdicao.maxValorReferencia}' required/>
                        </div>

                        <button type='submit' class="btn btn-primary">
                            <c:choose>
                                <c:when test="${requestScope.acaoFormulario == 'cadastrar'}">Cadastrar</c:when>
                                <c:when test="${requestScope.acaoFormulario == 'atualizar'}">Atualizar</c:when>
                                <c:otherwise>Enviar</c:otherwise>
                            </c:choose>
                        </button>
                    </form>
                    <div class="mt-3">
                        <a href='IndicadoresExame?op=listar'>Voltar para a Lista</a>
                    </div>
                </div>
            </div>
        </div>
    </body>
</html>
