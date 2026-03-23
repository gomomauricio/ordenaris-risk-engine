package com.models;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.Data;


 
public record EvaluacionRequest( 
	 
	 String empresaId,
	 BigDecimal montoSolicitado,
	 ProductoFinanciero producto,
	 LocalDate fechaSolicitud 
	
) {}	
	
	

