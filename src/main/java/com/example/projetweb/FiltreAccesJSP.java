package com.example.projetweb;

import java.io.IOException;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Redirige l'utilisateur sur l'accueil s'il est malin est tente d'accéder aux .jsp
@WebFilter("/*")
public class FiltreAccesJSP implements Filter{
    public void init(FilterConfig filterConfig) throws ServletException {
    }
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        String uri = httpRequest.getRequestURI();

        // Vérifie si l'URL se termine par .jsp et que c'est une requête GET
        if (uri.endsWith(".jsp") && httpRequest.getMethod().equalsIgnoreCase("GET")) {
            // Redirection de l'utilisateur vers la page d'Accueil
            httpResponse.sendRedirect("/projetWeb_war_exploded/Accueil");
        } else {
            // cas normal
            chain.doFilter(request, response);
        }
    }
    public void destroy() {
    }
}
