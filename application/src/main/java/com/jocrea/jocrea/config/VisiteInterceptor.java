/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jocrea.jocrea.config;

/**
 *
 * @author DELL
 */


import com.jocrea.jocrea.service.VisiteService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class VisiteInterceptor implements HandlerInterceptor {

    @Autowired
    private VisiteService visiteService;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String ip = request.getRemoteAddr();
        String page = request.getRequestURI();

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String utilisateur = (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getName()))
                ? auth.getName()
                : "Visiteur";

        visiteService.enregistrerVisite(ip, page, utilisateur);
        return true;
    }
}
