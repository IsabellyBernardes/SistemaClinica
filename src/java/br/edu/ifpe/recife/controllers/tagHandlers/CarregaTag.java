/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.edu.ifpe.recife.controllers.tagHandlers;

import br.edu.ifpe.recife.model.negocio.Medico;
import br.edu.ifpe.recife.model.negocio.Paciente;
import br.edu.ifpe.recife.model.repositorios.RepositorioMedico;
import br.edu.ifpe.recife.model.repositorios.RepositorioPaciente;
import java.io.IOException;
import javax.servlet.jsp.JspException;
import javax.servlet.jsp.PageContext;
import javax.servlet.jsp.tagext.SimpleTagSupport;

/**
 *
 * @author isabe
 */
public class CarregaTag extends SimpleTagSupport {

    private String entidade;
    private String var;
    private String escopo;
    private String id; 

    public void setEntidade(String entidade) { this.entidade = entidade; }
    public void setVar(String var) { this.var = var; }
    public void setEscopo(String escopo) { this.escopo = escopo; }
    public void setId(String id) { this.id = id; }

    @Override
    public void doTag() throws JspException, IOException {

        Object resultado = null;


        if ("medico".equalsIgnoreCase(this.entidade)) {

            if (this.id != null && !this.id.isEmpty()) {
                resultado = RepositorioMedico.ler(this.id);
            } else {
                resultado = RepositorioMedico.lerTudo();
            }
        } else if ("paciente".equalsIgnoreCase(this.entidade)) {
    if (this.id != null && !this.id.isEmpty()) {
        resultado = RepositorioPaciente.ler(this.id);
    } else {
        resultado = RepositorioPaciente.lerTudo(); 
    }
        }

        int scope;
        if ("requisicao".equalsIgnoreCase(this.escopo)) {
            scope = PageContext.REQUEST_SCOPE;
        } else if ("sessao".equalsIgnoreCase(this.escopo)) {
            scope = PageContext.SESSION_SCOPE;
        } else if ("aplicacao".equalsIgnoreCase(this.escopo)) {
            scope = PageContext.APPLICATION_SCOPE;
        } else {
            scope = PageContext.PAGE_SCOPE;
        }

        getJspContext().setAttribute(this.var, resultado, scope);
    }
}
