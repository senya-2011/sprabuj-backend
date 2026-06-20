package com.sprabuj.backend.controller

import com.sprabuj.backend.api.HealthApi
import com.sprabuj.backend.model.CheckHealth200Response
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.RestController

@RestController
class HealthController(
): HealthApi {
    override fun checkHealth(): ResponseEntity<CheckHealth200Response> {
        return ResponseEntity.ok(CheckHealth200Response("OK"))
    }
}