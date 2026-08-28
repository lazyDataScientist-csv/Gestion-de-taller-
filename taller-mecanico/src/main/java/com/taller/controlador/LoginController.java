package com.taller.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 *
 * @author Danie
 */
@Controller
public class LoginController {

    /**
     *
     * @return
     */
    @GetMapping("/login")
    public String showLoginForm() {
        // Devuelve el archivo login.html que ya creaste en templates
        return "login";
    }
}