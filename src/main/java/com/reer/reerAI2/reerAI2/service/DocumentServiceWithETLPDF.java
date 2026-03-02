package com.reer.reerAI2.reerAI2.service;


import jakarta.annotation.PostConstruct;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.ExtractedTextFormatter;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.reader.pdf.config.PdfDocumentReaderConfig;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DocumentServiceWithETLPDF {

    private final VectorStore vectorStore;

    private final Resource resource;

    public DocumentServiceWithETLPDF(@Value("classpath:/The-Silent-City-of-Varuna.pdf") Resource resource, VectorStore vectorStore) {
        this.resource = resource;
        this.vectorStore = vectorStore;
    }

    @PostConstruct
    public void pdfWork() {
        // Extract Document
        PagePdfDocumentReader reader = new PagePdfDocumentReader(resource);
        PdfDocumentReaderConfig.builder()
                .withPageTopMargin(0)
                .withPageExtractedTextFormatter(
                        ExtractedTextFormatter.builder()
                                .withNumberOfTopTextLinesToDelete(0)
                                .build()
                )
                .withPagesPerDocument(1)
                .build();
        List<Document> read = reader.read();
        // Transform Document
        TokenTextSplitter splitter = new TokenTextSplitter(400, 350, 5, 10000, true);

        List<Document> apply = splitter.apply(read);
        // save to the storage
        vectorStore.add(apply);

    }
}
