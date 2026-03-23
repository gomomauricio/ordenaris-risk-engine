package com.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.engine.OrdenarisRiskEngine;
import com.models.EvaluacionRequest;
import com.models.EvaluacionResponse;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/riesgo")
@AllArgsConstructor
public class OrdenarisRiskEngineController 
{
	 
	private final OrdenarisRiskEngine engine;   
	
    @PostMapping("/evaluar")
    public ResponseEntity<EvaluacionResponse> evaluar(@RequestBody EvaluacionRequest solicitud) {

    	EvaluacionResponse response = engine.evaluate(solicitud);

        return ResponseEntity.ok(response);
    }

}
