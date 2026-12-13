package com.aneesh.security;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("basic")
class BasicSecurityTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void homeIsPublic() throws Exception {
        mockMvc.perform(get("/home")).andExpect(status().isOk());
    }

    @Test
    void anonymousApiCallIsUnauthorized() throws Exception {
        mockMvc.perform(get("/api/user/profile")).andExpect(status().isUnauthorized());
    }

    @Test
    void userCannotOpenAdminPage() throws Exception {
        mockMvc.perform(get("/api/admin/dashboard").with(httpBasic("user", "password")))
                .andExpect(status().isForbidden());
    }

    @Test
    void adminCanOpenAdminPage() throws Exception {
        mockMvc.perform(get("/api/admin/dashboard").with(httpBasic("admin", "adminpassword")))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = "USER")
    void mockUserCanOpenProfile() throws Exception {
        mockMvc.perform(get("/api/user/profile")).andExpect(status().isOk());
    }
}
