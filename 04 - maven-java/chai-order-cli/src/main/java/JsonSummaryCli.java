import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Map;

public class JsonSummaryCli {
    public static void main(String[] args) throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();

        Map<String, Object> summary = Map.of(
                "course", "Backend Engineer",
                "platform", "udemy",
                "lesson", 500
        );

        String json = objectMapper.writeValueAsString(summary);
        System.out.println(json);
    }
}