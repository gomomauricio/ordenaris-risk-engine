package com.models;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

 
public record EvaluacionResponse ( 
	
	 Riesgo nivel_riesgo,
	 List<ReglaResult> reglas_evaluadas,
	 String motivo 
) {}
 
