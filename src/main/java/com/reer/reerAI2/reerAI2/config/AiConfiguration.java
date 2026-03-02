package com.reer.reerAI2.reerAI2.config;

import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfiguration {

    //    private final JdbcChatMemoryRepository jdbcChatMemoryRepository;
//
//    public AiConfiguration(JdbcChatMemoryRepository jdbcChatMemoryRepository) {
//        this.jdbcChatMemoryRepository = jdbcChatMemoryRepository;
//    }
//
//    @Bean
//    public ChatMemory chatMemory() {
//        return MessageWindowChatMemory.builder()
//                .chatMemoryRepository(jdbcChatMemoryRepository)
//                .maxMessages(10)
//                .build();
//    }
//    @Bean
//    @Primary
//    public EmbeddingModel embeddingModelLocalForMariaDb(@Qualifier("openAiEmbeddingModel") EmbeddingModel openAiEmbeddingModel) {
//        return openAiEmbeddingModel;
//    }
//    @Bean
//    @Primary
//    public EmbeddingModel ollamaEmbeddingModel() {
//        new EmbeddingModel(new OllamaEmbeddingModel());
//    }
}
