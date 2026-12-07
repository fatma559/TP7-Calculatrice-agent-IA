
package com.exemple.assistant;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
public class DiagnosticDemarrage implements ApplicationRunner {

    private final Environment env;

    public DiagnosticDemarrage(Environment env) {
        this.env = env;
    }

    @Override
    public void run(ApplicationArguments args) {

        String cle = env.getProperty("spring.ai.openai.api-key", "");
        String modele = env.getProperty("spring.ai.openai.chat.model", "NON CONFIGURE");
        String baseUrl = env.getProperty("spring.ai.openai.base-url", "NON CONFIGURE");

        boolean espaces = cle.chars()
                .anyMatch(Character::isWhitespace);

        System.out.println("\n========== DIAGNOSTIC GROQ ==========");

        System.out.println("Application : "
                + env.getProperty("spring.application.name"));

        System.out.println("Clé API définie : "
                + !cle.isBlank());

        System.out.println("Longueur de la clé : "
                + cle.length());

        System.out.println("Format Groq (gsk_) : "
                + cle.startsWith("gsk_"));

        System.out.println("Présence d'espaces : "
                + espaces);

        System.out.println("Base URL : " + baseUrl);

        System.out.println("Modèle : " + modele);

        System.out.println("GROQ_API_KEY disponible : "
                + (System.getenv("GROQ_API_KEY") != null));

        System.out.println("=====================================\n");
    }
}
