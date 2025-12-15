package at.fhtw.swen.elkdemo.services.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.OffsetDateTime;


@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Document {

    private Integer id;
    private String title = "";
    private String content = "";

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private OffsetDateTime created;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private OffsetDateTime modified;

    private String archiveSerialNumber;
    private String originalFileName;
    private String archivedFileName;

    public Document(Integer id, String title, String content) {
        this.id = id;
        this.title = title;
        this.content = content;

        this.created = OffsetDateTime.now();
        this.modified = OffsetDateTime.now();
    }
}

