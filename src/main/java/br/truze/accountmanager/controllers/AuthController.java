package br.pucminas_accmanager.accountmanager.controllers;

import br.pucminas_accmanager.accountmanager.models.dtos.LoginDTO;
import br.pucminas_accmanager.accountmanager.models.dtos.UserInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/v1/auth/")
@Tag(name = "Auth Controller", description = "Controlador de operações de autenticação")
public class AuthController {

    private final AuthenticationManager AUTH_MANAGER;

    private final Logger LOG;

    public AuthController(AuthenticationManager authenticationManager){
        this.AUTH_MANAGER = authenticationManager;
        this.LOG = LoggerFactory.getLogger(this.getClass());
    }

    @Operation(
        summary = "Retorna informações do usuário atual",
        description = "Retorna os dados de email / permissões do usuário atual",
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "Informações recuperadas",
                content =  @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = UserInfo.class)
                )
            )
        }
    )
    @GetMapping("me")
    public ResponseEntity<UserInfo> me(
        Principal principal
    ) {

        LOG.info(">> GET /api/v1/auth/me");

        Authentication authentication = (Authentication) principal;
        UserDetails user_details = (UserDetails) authentication.getPrincipal();

        return ResponseEntity.ok(new UserInfo(
                user_details.getUsername(),
                user_details.getAuthorities().stream().map(Object::toString).toList()
        ));
    }

    @Operation(
        summary = "Realizar autenticação",
        description = "Recebe um objeto JSON e retorna o status do login",
        requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Objeto JSON contendo os detalhes do usuário à ser autenticado",
            required = true,
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = LoginDTO.class)
            )
        ),
        responses = {
            @ApiResponse(
                responseCode = "200",
                description = "Usuário autenticado com sucesso"
            ),
            @ApiResponse(
                responseCode = "400",
                description = "Email ou senha incorreto"
            )
        }
    )
    @PostMapping
    public ResponseEntity login(
        @RequestBody LoginDTO dto
    ){

        LOG.info(">> POST /api/v1/auth/");

        UsernamePasswordAuthenticationToken token =
                new UsernamePasswordAuthenticationToken(dto.email(), dto.password());

        try{
            AUTH_MANAGER.authenticate(token);
        }catch (Exception e){
            return ResponseEntity.status(400).build();
        }

        return ResponseEntity.ok().build();
    }
}
