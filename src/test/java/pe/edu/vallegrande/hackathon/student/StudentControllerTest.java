package pe.edu.vallegrande.hackathon.student;

import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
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
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldListSeedStudents() throws Exception {
        mockMvc.perform(get("/v1/api/student"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].dni", hasItem("74859612")));
    }

    @Test
    void shouldCreateStudent() throws Exception {
        String body = """
                {
                  "dni": "71234567",
                  "firstName": "Ana",
                  "lastName": "Flores",
                  "promotion": "AS241",
                  "date": "2025-12-05"
                }
                """;

        mockMvc.perform(post("/v1/api/student")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.dni").value("71234567"))
                .andExpect(jsonPath("$.active").value(true));
    }

    @Test
    void shouldRejectInvalidStudent() throws Exception {
        String body = """
                {
                  "dni": "123",
                  "firstName": "Ana123",
                  "lastName": "",
                  "promotion": "AS 241",
                  "date": "2099-12-31"
                }
                """;

        mockMvc.perform(post("/v1/api/student")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Datos invalidos"))
                .andExpect(jsonPath("$.errors.dni").exists())
                .andExpect(jsonPath("$.errors.firstName").exists())
                .andExpect(jsonPath("$.errors.lastName").exists())
                .andExpect(jsonPath("$.errors.promotion").exists())
                .andExpect(jsonPath("$.errors.date").exists());
    }

    @Test
    void shouldSoftDeleteAndRestoreStudent() throws Exception {
        mockMvc.perform(delete("/v1/api/student/1"))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/v1/api/student/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.active").value(false));

        mockMvc.perform(put("/v1/api/student/1/restore"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.active").value(true));
    }
}
