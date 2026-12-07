package com.exemple.assistant.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// Diagnostic : affiche la cause exacte d'une erreur de l'agent (Groq, MCP, memoire...)
// dans la reponse de Swagger UI et dans la console, au lieu d'un 500 vide.
@RestControllerAdvice
public class ErreursHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> erreur(Exception e) {
        StringBuilder sb = new StringBuilder("ERREUR DE L'AGENT\n");
        Throwable t = e;
        int niveau = 0;
        while (t != null && niveau < 6) {
            sb.append(niveau == 0 ? "" : "Caused by: ")
                    .append(t.getClass().getName()).append(" : ").append(t.getMessage()).append("\n");
            t = t.getCause();
            niveau++;
        }
        System.out.println("[assistant-service] " + sb);
        e.printStackTrace();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .contentType(MediaType.TEXT_PLAIN)
                .body(sb.toString());
    }
}
