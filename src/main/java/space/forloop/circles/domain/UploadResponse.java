package space.forloop.circles.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * @author Chris Turner (***REDACTED-EMAIL***)
 */
@Data
@Builder
@Document
@NoArgsConstructor
@AllArgsConstructor
public class UploadResponse {

    private String id;

}
