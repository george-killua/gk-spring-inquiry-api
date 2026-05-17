package dev.gkcoding.inquiry;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class InquiryControllerTest {
    @Autowired
    MockMvc mvc;

    @Test
    void healthReturnsOk() throws Exception {
        mvc.perform(get("/api/health"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.status").value("ok"));
    }

    @Test
    void createsInquiry() throws Exception {
        var body = """
            {
              "name":"George",
              "email":"info@gkcoding.dev",
              "phone":"+436642623132",
              "service":"Android app",
              "message":"Build a clean app demo"
            }
            """;

        mvc.perform(post("/api/inquiries").contentType(MediaType.APPLICATION_JSON).content(body))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").exists())
            .andExpect(jsonPath("$.inquiry.service").value("Android app"));
    }

    @Test
    void rejectsInvalidEmail() throws Exception {
        var body = """
            {
              "name":"George",
              "email":"bad-email",
              "service":"Android app",
              "message":"Build a clean app demo"
            }
            """;

        mvc.perform(post("/api/inquiries").contentType(MediaType.APPLICATION_JSON).content(body))
            .andExpect(status().isBadRequest());
    }
}
