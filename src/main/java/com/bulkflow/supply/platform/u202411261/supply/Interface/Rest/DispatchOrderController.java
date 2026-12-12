package com.bulkflow.supply.platform.u202411261.supply.Interface.Rest;


import com.bulkflow.supply.platform.u202411261.supply.Appplication.Commands.CreateDispatchOrderCommand;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/v1/dispatch-orders", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Dispatch Orders", description = "Dispatch order management endpoints")
public class DispatchOrderController {


    @PostMapping
    @Operation(
            summary = "Create a new dispatch order",
            description = "Creates a new dispatch order with the provided details."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Dispatch order created successfully",
                    content = @Content(schema = @Schema(implementation = CreateDispatchOrderCommand.class))
            ),
            @ApiResponse(responseCode = "400", description = "Invalid input data"),
            @ApiResponse(responseCode = "409", description = "Conflict - dispatch order already exists")
    })
    public ResponseEntity<?> createDispatchOrder(@Valid @RequestBody CreateDispatchOrderCommand resource) {

        // Implementation logic for creating a dispatch order goes here
        return ResponseEntity.status(201).build();
    }
}
