package interview_practice.dto;

import lombok.Data;

@Data
public class AddBookRequest {
    private String title;
    private int publishedYear;
}
