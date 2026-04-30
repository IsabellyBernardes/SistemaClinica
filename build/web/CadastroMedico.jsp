<%-- 
    Document   : CadastroMedico
    Created on : Jun 9, 2025, 12:48:02 PM
    Author     : isabe
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Médico</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body class="bg-light">
        <div class="container mt-5 mb-5">
            <div class="row justify-content-center">
                <div class="col-md-6">
                    <div class="card shadow-sm">
                        <div class="card-body p-4">
                            <h3 class="card-title text-center mb-4">Cadastro de Novo Médico</h3>

                            <form method="post" action="Medicos">
                                <input type="hidden" name="op" value="cadastrar"/>
                                <div class="mb-3">
                                    <label for="crm" class="form-label">CRM</label>
                                    <input type="text" class="form-control" name="crm" id="crm" required>
                                </div>
                                <div class="mb-3">
                                    <label for="nome" class="form-label">Nome Completo</label>
                                    <input type="text" class="form-control" name="nome" id="nome" required>
                                </div>
                                <div class="mb-3">
                                    <label for="especialidade" class="form-label">Especialidade</label>
                                    <input type="text" class="form-control" name="especialidade" id="especialidade" required>
                                </div>
                                <div class="mb-3">
                                    <label for="contato" class="form-label">Contato (Telefone)</label>
                                    <input type="text" class="form-control" name="contato" id="contato" required>
                                </div>
                                <hr>
                                <div class="mb-3">
                                    <label for="senha" class="form-label">Senha</label>
                                    <input type="password" class="form-control" name="senha" id="senha" required>
                                </div>
                                <div class="mb-3">
                                    <label for="confirmarSenha" class="form-label">Confirme a Senha</label>
                                    <input type="password" class="form-control" name="confirmarSenha" id="confirmarSenha" required>
                                </div>

                                <div class="d-grid gap-2">
                                    <button type="submit" class="btn btn-success">Finalizar Cadastro</button>
                                    <a href="loginMedico.jsp" class="btn btn-secondary">Voltar para o Login</a>
                                </div>
                            </form>
                            
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </body>
</html>
