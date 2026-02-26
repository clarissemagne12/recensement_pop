package org.example.recensement;

//import org.example.recensement.WithMockUser;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class SecurityTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void accessDeniedWithoutLogin() throws Exception {
        mockMvc.perform(get("/api/admin/test"))
                .andExpect(status().isUnauthorized()); // 401
    }

//    @Test
//    @WithMockUser(roles = "USER")
//    void accessDeniedForNonAdmin() throws Exception {
//        mockMvc.perform(get("/api/admin/test"))
//                .andExpect(status().isForbidden()); // 403
//    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void accessAllowedForAdmin() throws Exception {
        mockMvc.perform(get("/api/admin/test"))
                .andExpect(status().isOk()); // 200
    }
}