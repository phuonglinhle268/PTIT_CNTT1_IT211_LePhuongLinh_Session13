package re.edu.hackathon.common;


import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {

    private int statusCode;

    private String message;

    private T data;

    private Object error;

    private LocalDateTime timestamp;
}
