package at.fhtw.swen.elkdemo;

import at.fhtw.swen.elkdemo.services.dto.Document;
import at.fhtw.swen.elkdemo.services.impl.ElasticsearchService;
import co.elastic.clients.elasticsearch._types.Result;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.OffsetDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Slf4j
class ElasticsearchServiceTest {
    private Document doc;

    @Autowired
    private ElasticsearchService esService;

    @BeforeEach
    void setup() throws IOException {
        doc = new Document();
        doc.setId(-12345678);
        doc.setTitle( "Hands-On Elasticsearch" );
        doc.setCreated(OffsetDateTime.now());
        doc.setArchivedFileName( "ELASTICSEARCH.md" );
        doc.setOriginalFileName( "ELASTICSEARCH.md" );
        doc.setContent( Files.readString(Path.of("ELASTICSEARCH.md"), StandardCharsets.UTF_8 ) );
    }

    @AfterEach
    void cleanup() {
        esService.deleteDocumentById(doc.getId());
    }


    @Test
    void indexDocumentTest() throws IOException {
        var result = esService.indexDocument(doc);
        assertEquals(Result.Created, result);
    }

    @Test
    void getDocumentById_found() throws IOException {
        var resultIndexed = esService.indexDocument(doc);
        assertEquals(Result.Created, resultIndexed);

        Optional<Document> result = esService.getDocumentById(doc.getId());
        assertNotNull(result);
        assertTrue(result.isPresent());
        assertEquals( doc.getTitle(), result.get().getTitle());
    }

    @Test
    void getDocumentById_notFound() {
        Optional<Document> result = esService.getDocumentById(-1);
        assertNotNull(result);
        assertFalse(result.isPresent());
    }

}