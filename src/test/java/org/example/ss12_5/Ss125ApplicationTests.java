package org.example.ss12_5;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class Ss125ApplicationTests {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void contextLoads() {
    }

    @Test
    void doctorListPageRenders() throws Exception {
        mockMvc.perform(get("/med-manager/").contextPath("/med-manager"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Danh sach bac si hien co")))
                .andExpect(content().string(containsString("DOC-001")));
    }

    @Test
    void doctorFormPageRenders() throws Exception {
        mockMvc.perform(get("/med-manager/doctors/new").contextPath("/med-manager"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Them moi bac si")))
                .andExpect(content().string(containsString("application.properties")));
    }
}
