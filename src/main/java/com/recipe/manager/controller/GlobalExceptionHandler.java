package com.recipe.manager.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@ControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(Exception.class)
    public String handleException(Exception e, Model model, RedirectAttributes redirectAttributes) {
        String errorMessage = "An error occurred: " + e.getMessage();
        if (e.getCause() != null) {
            errorMessage += " - " + e.getCause().getMessage();
        }
        redirectAttributes.addFlashAttribute("error", errorMessage);
        return "redirect:/recipes";
    }
}

