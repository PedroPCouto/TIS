package br.pucminas_accmanager.accountmanager.controllers;

import br.pucminas_accmanager.accountmanager.exceptions.ErrorResponseDTO;
import br.pucminas_accmanager.accountmanager.models.Bill;
import br.pucminas_accmanager.accountmanager.models.dtos.BillCreateDTO;
import br.pucminas_accmanager.accountmanager.models.dtos.BillCreatedDTO;
import br.pucminas_accmanager.accountmanager.services.BillService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/bill/")
@Tag(name = "Bill Controller", description = "Controlador de operações de faturas")
public class BillController {
    private final BillService BILL_SERVICE;
    private final Logger LOG;

    public BillController(BillService billService) {
        this.BILL_SERVICE = billService;
        this.LOG = LoggerFactory.getLogger(this.getClass());
    }

    @Operation(
            summary = "Criar uma nova fatura",
            description = "Recebe um objeto JSON e retorna a confirmação da criação de fatura.",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Objeto JSON contendo os detalhes do item a ser criado",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = BillCreateDTO.class)
                    )
            ),
            responses = {
                    @ApiResponse(
                            responseCode = "201",
                            description = "Fatura criada com sucesso",
                            content =  @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = BillCreatedDTO.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Provedor inexistente",
                            content =  @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ErrorResponseDTO.class)
                            )
                    ),
            }
    )
    @PostMapping
    public ResponseEntity createBill(
            @RequestBody BillCreateDTO dto
    ){

        LOG.info(">> POST /api/v1/bill/");

        Bill bill = BILL_SERVICE.createBill(dto);

        return ResponseEntity.status(201).body(
                new BillCreatedDTO(
                        bill.getId()
                )
        );
    }
}
