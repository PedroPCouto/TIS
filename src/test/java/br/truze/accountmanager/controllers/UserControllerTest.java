package br.pucminas_accmanager.accountmanager.controllers;

import br.pucminas_accmanager.accountmanager.TestUtils;
import br.pucminas_accmanager.accountmanager.exceptions.types.EmailAlreadyExistsException;
import br.pucminas_accmanager.accountmanager.models.User;
import br.pucminas_accmanager.accountmanager.models.dtos.UserCreateDTO;
import br.pucminas_accmanager.accountmanager.services.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@ExtendWith(MockitoExtension.class)
public class UserControllerTest {

    private MockMvc mockMvc;

    @Mock
    private UserService service;

    @InjectMocks
    private UserController controller;

    private ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setup(){
        mockMvc = MockMvcBuilders.
                standaloneSetup(controller)
                .build();
    }


    @Test
    void createUserSuccess() throws Exception {

        User user_return = TestUtils.createUser();

        UserCreateDTO dto = TestUtils.createUserCreateDTO();

        when(service.createUser(any(UserCreateDTO.class))).thenReturn(user_return);

        MvcResult mvcResult = mockMvc.perform(
            post("/api/v1/user/")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto))
        ).andReturn();

        assertEquals(201, mvcResult.getResponse().getStatus());
    }

    @Test
    void createUserFail() throws Exception {

        UserCreateDTO dto = TestUtils.createUserCreateDTO();

        when(service.createUser(any(UserCreateDTO.class))).thenThrow(new EmailAlreadyExistsException(dto.email()));

        MvcResult mvcResult = mockMvc.perform(
                post("/api/v1/user/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto))
        ).andReturn();

        assertEquals(409, mvcResult.getResponse().getStatus());
    }

}
