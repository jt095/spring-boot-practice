package interview_practice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Author {
    @Id @GeneratedValue
    private Long id;
    private String name;
}
