package at.fhtw.swen.elkdemo;

import at.fhtw.swen.elkdemo.services.dto.Document;
import at.fhtw.swen.elkdemo.services.impl.ElasticsearchService;
import co.elastic.clients.elasticsearch._types.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

@SpringBootApplication
@Slf4j
public class ElkDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(ElkDemoApplication.class, args);
    }

    @Bean
    CommandLineRunner run(ElasticsearchService elkService) {
        return (args) -> {
            String fileName = "ELASTICSEARCH.md";
            String docContent = Files.readString(Path.of(fileName), StandardCharsets.UTF_8 );
            Document doc = new Document(4711, "Hands-On Elasticsearch", docContent);
            doc.setOriginalFileName(fileName);
            log.info("Loaded document {} to index ({} chars) ", fileName, docContent.length());

            // is document in the index already?
            var indexedDoc = elkService.getDocumentById(doc.getId());
            if ( indexedDoc.isEmpty() ) {
                log.info("Document {} not in index", doc.getId());
                // index the document
                var result = elkService.indexDocument(doc);
                log.info("Indexed document {}: {}", doc.getId(), result);
                if ( result.equals(Result.Created) || result.equals(Result.Updated) )
                    indexedDoc = elkService.getDocumentById(doc.getId());
                else
                    log.error("Failed to index document {}: {}", doc.getId(), result);
            }
            else
                log.info("Document {} already in index", doc.getId());

            if ( indexedDoc.isPresent() ) {
                // delete the document
                var result = elkService.deleteDocumentById(doc.getId());
                log.info("(Finally) Deleted document {}: {}", doc.getId(), result);
                if ( !result )
                    log.error("Failed to delete document {}", doc.getId());
            }
        };
    }
}
