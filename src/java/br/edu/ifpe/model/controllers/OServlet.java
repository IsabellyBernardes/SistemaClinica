/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.edu.ifpe.model.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author isabe
 */
@WebServlet(name = "OServlet", urlPatterns = {"/caminho/*"})
public class OServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String url = request.getPathInfo();
        
        System.out.println(url);
        
        switch(url){
            case "/indexMedico":
                getServletContext().getRequestDispatcher("/indexMedico.jsp")
                        .forward(request, response);
                return;
            case "/loginMedico":
                getServletContext().getRequestDispatcher("/loginMedico.jsp")
                        .forward(request, response);
                return;
            case "/menuMedico":
                getServletContext().getRequestDispatcher("/menuMedico.jsp")
                        .forward(request, response);
                return; 
            case "/listaPacientes":
                getServletContext().getRequestDispatcher("/listaPacientes.jsp")
                        .forward(request, response);
                return;
            case "/cadastroPaciente":
                getServletContext().getRequestDispatcher("/cadastroPaciente.jsp")
                        .forward(request, response);
                return;
        }
        
        return;
        
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
