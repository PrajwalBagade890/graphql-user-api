package com.example.users;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc
class UserIntegrationTest {
 @Autowired MockMvc mvc; @Autowired ObjectMapper mapper; @Autowired UserRepository repository;
 private org.springframework.test.web.servlet.ResultActions send(String query) throws Exception {return mvc.perform(post("/graphql").contentType(MediaType.APPLICATION_JSON).content(mapper.writeValueAsString(Map.of("query",query))));}
 @Test void queryUser() throws Exception { User u=repository.save(new User("Test User","query@example.com")); send("{ getUser(id: \""+u.getId()+"\") { id name email } }").andExpect(status().isOk()).andExpect(jsonPath("$.data.getUser.name").value("Test User")).andExpect(jsonPath("$.errors").doesNotExist()); }
 @Test void createUser() throws Exception {send("mutation { createUser(name: \"Alice\", email: \"alice@example.com\") { id email } }").andExpect(status().isOk()).andExpect(jsonPath("$.data.createUser.email").value("alice@example.com"));}
 @Test void invalidEmail() throws Exception {send("mutation { createUser(name: \"Alice\", email: \"bad\") { id } }").andExpect(status().isOk()).andExpect(jsonPath("$.errors[0].message").value("Invalid email address"));}
}
