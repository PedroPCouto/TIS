package br.pucminas_accmanager.accountmanager.controllers;

import br.pucminas_accmanager.accountmanager.exceptions.ErrorResponseDTO;
import br.pucminas_accmanager.accountmanager.models.Bill;
import br.pucminas_accmanager.accountmanager.models.Client;
import br.pucminas_accmanager.accountmanager.models.dtos.*;
import br.pucminas_accmanager.accountmanager.services.ClientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/client/")
@Tag(name = "Client Controller", description = "Controlador de operações no client")
public class ClientController {
    private final ClientService CLIENT_SERVICE;
    private final Logger LOG;

    public ClientController(ClientService CLIENT_SERVICE) {
        this.CLIENT_SERVICE = CLIENT_SERVICE;
        this.LOG = LoggerFactory.getLogger(this.getClass());
    }

    @Operation(
            summary = "Criar uma novo cliente",
            description = "Recebe um objeto JSON e retorna a confirmação da criação de cliente.",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Objeto JSON contendo os detalhes do item a ser criado",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ClientCreateDTO.class)
                    )
            ),
            responses = {
                    @ApiResponse(
                            responseCode = "201",
                            description = "Client criado com sucesso",
                            content =  @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ClientCreatedDTO.class)
                            )
                    )
            }
    )
    @PostMapping
    public ResponseEntity createClient(
            @RequestBody ClientCreateDTO dto
    ){

        LOG.info(">> POST /api/v1/client/");

        Client client = CLIENT_SERVICE.createClient(dto);

        return ResponseEntity.status(201).body(
                new ClientCreatedDTO(
                        client.getId()
                )
        );
    }


    @Operation(
            summary = "Atualizar um cliente",
            description = "Recebe um objeto JSON e retorna a confirmação da atualização do cliente.",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Objeto JSON contendo os detalhes do item a ser criado",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ClientUpdateDTO.class)
                    )
            ),
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Client atualizado com sucesso",
                            content =  @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ClientUpdatedDTO.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Cliente não encontrado na base",
                            content =  @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ErrorResponseDTO.class)
                            )
                    )
            }
    )
    @PutMapping
    public ResponseEntity<?> updateClient(
            @RequestBody ClientUpdateDTO dto
    ) throws NoSuchFieldException, IllegalAccessException {
        LOG.info(">> PUT /api/v1/client/");

        Client client = CLIENT_SERVICE.updateClient(dto);
        return ResponseEntity.status(200).body(
                new ClientUpdatedDTO(
                        client.getId()
                )
        );
    }


    @Operation(
            summary = "Obter cliente",
            description = "Recebe um objeto Id e retorna o cliente.",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Client encontrado",
                            content =  @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ClientCreatedDTO.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Cliente não encontrado na base",
                            content =  @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ErrorResponseDTO.class)
                            )
                    )
            }
    )
    @GetMapping
    public ResponseEntity<?> getClient(@RequestParam(name = "id") UUID clientId) {
        LOG.info(">> GET /api/v1/client/");
        return ResponseEntity.status(200).body(
                CLIENT_SERVICE.getClientByCompany(clientId)
        );
    }
}
