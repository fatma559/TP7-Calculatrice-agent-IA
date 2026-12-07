
package com.exemple.assistant.agent;

import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Service;

@Service
public class CalculatriceAgent {

    private final ChatClient chatClient;

    public CalculatriceAgent(
            ChatClient.Builder builder,
            ChatMemory chatMemory,
            ToolCallbackProvider outils) {

        this.chatClient = builder

                // Instructions principales de l'assistant
                .defaultSystem("""
                        Tu es l'assistant de la calculatrice.
                        Tu réponds toujours en français et brièvement.

                        Pour TOUT calcul (somme, soustraction,
                        multiplication, division), tu dois obligatoirement
                        utiliser les outils fournis.

                        Tu ne calcules jamais toi-même,
                        même si le calcul est simple.

                        Pour enregistrer, lister ou relire des opérations,
                        utilise obligatoirement les outils de l'historique.

                        Si une question ne concerne ni les calculs
                        ni l'historique, réponds exactement :
                        JE NE SAIS PAS.

                        Quand un outil renvoie une erreur,
                        explique-la à l'utilisateur sans l'inventer.
                        """)

                // Configuration Groq
                // include_reasoning doit être un booléen
                .defaultOptions(
                        OpenAiChatOptions.builder()
                                .extraBody(Map.of("include_reasoning", false))
                )
                // Mémoire conversationnelle
                .defaultAdvisors(
                        MessageChatMemoryAdvisor.builder(chatMemory).build()
                )

                // Outils MCP
                // Calcul : somme, soustraction, multiplication, division
                // Historique : enregistrer, lister, lire
                .defaultTools(outils.getToolCallbacks())

                .build();
    }

    // Répondre à une question dans une conversation donnée
    public String repondre(
            String conversationId,
            String question) {

        return chatClient.prompt()
                .user(question)
                .advisors(a -> a.param(
                        ChatMemory.CONVERSATION_ID,
                        conversationId
                ))
                .call()
                .content();
    }
}
