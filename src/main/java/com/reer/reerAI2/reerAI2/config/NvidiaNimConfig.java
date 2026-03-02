package com.reer.reerAI2.reerAI2.config;

import com.reer.reerAI2.reerAI2.advisor.JsonOnlyAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration

public class NvidiaNimConfig {


    @Autowired
    private VectorStore vectorStore;

    @Bean("nvidiaClient")
    ChatClient nvidiaClient(
            @Qualifier("openAiChatModel") ChatModel model
    ) {
        QuestionAnswerAdvisor questionAnswerAdvisor = QuestionAnswerAdvisor.builder(vectorStore)
                .searchRequest(
                        SearchRequest.builder()

                                .similarityThreshold(0.3d)
                                .topK(5)
                                .build()
                ).build();

        return ChatClient.builder(model)

                .defaultAdvisors(
                        List.of(
                                questionAnswerAdvisor,
                                new JsonOnlyAdvisor(),
                                new SimpleLoggerAdvisor(),
                                new SafeGuardAdvisor(List.of("illegal work")))
                )

                .defaultOptions(ChatOptions.builder()
                        .model("meta/llama3-8b-instruct")
                        .temperature(0.5)
                        .maxTokens(700)
                        .build())
                .build();
    }
}
