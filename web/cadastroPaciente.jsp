<%-- 
    Document   : cadastroPaciente
    Created on : Jun 9, 2025, 2:19:55 PM
    Author     : isabe
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Cadastro de Paciente</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container mt-4">
        <div class="card" style="max-width: 40rem;">
            <div class="card-header"><h3>Cadastro de Novo Paciente</h3></div>
            <div class="card-body">
                <form method="post" action="Pacientes">
                    <input type="hidden" name="op" value="cadastrar"/>
                    <div class="mb-3">
                        <label class="form-label">CPF</label>
                        <input type="text" class="form-control" name="cpf" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Nome</label>
                        <input type="text" class="form-control" name="nome" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Endereço</label>
                        <input type="text" class="form-control" name="endereco" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Contato</label>
                        <input type="text" class="form-control" name="contato" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Plano de Saúde</label>
                        <input type="text" class="form-control" name="plano" required>
                    </div>
                    <button type="submit" class="btn btn-primary">Cadastrar</button>
                    <a href="listaPacientes.jsp" class="btn btn-secondary">Cancelar</a>
                </form>
            </div>
        </div>
    </div>
</body>
</html>