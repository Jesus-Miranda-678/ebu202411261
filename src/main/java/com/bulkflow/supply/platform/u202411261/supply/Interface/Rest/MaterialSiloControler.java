package com.bulkflow.supply.platform.u202411261.supply.Interface.Rest;


import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/v1/material-silos ", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Material Silos", description = "Material silo management endpoints")
public class MaterialSiloControler {
}
