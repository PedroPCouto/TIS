package br.pucminas_accmanager.accountmanager.controllers;

import br.pucminas_accmanager.accountmanager.exceptions.ErrorResponseDTO;
import br.pucminas_accmanager.accountmanager.models.User;
import br.pucminas_accmanager.accountmanager.models.dtos.UserCreateDTO;
import br.pucminas_accmanager.accountmanager.models.dtos.UserCreatedDTO;
import br.pucminas_accmanager.accountmanager.services.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user/")
@Tag(name = "User Controller", description = "Controlador de operações do usuário")
public class UserController {

    private final UserService USER_SERVICE;

    private final Logger LOG;

    public UserController(UserService userService){
        this.USER_SERVICE = userService;
        this.LOG = LoggerFactory.getLogger(this.getClass());
    }

    @Operation(
        summary = "Criar um novo usuário",
        description = "Recebe um objeto JSON e retorna a confirmação da criação do usuário.",
        requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Objeto JSON contendo os detalhes do item a ser criado",
            required = true,
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = UserCreateDTO.class)
            )
        ),
        responses = {
            @ApiResponse(
                responseCode = "201",
                description = "Usuário criado com sucesso",
                content =  @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = UserCreatedDTO.class)
                )
            ),
            @ApiResponse(
                responseCode = "409",
                description = "Email já utilizado na base",
                content =  @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponseDTO.class)
                )
            )
        }
    )
    @PostMapping
    public ResponseEntity createUser(
            @RequestBody UserCreateDTO dto
    ){

        LOG.info(">> POST /api/v1/user/");

        User user = USER_SERVICE.createUser(dto);

        return ResponseEntity.status(201).body(
            new UserCreatedDTO(
                user.getId()
            )
        );
    }
}
