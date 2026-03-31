package com.engine.rules;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

 
import com.models.ReglaResult;
import com.models.Riesgo;
import com.models.RiesgoContext;
import com.models.RiesgoRule;
import com.providers.DatosContablesProvider;

@Component
public class AltaSolicitudRule implements RiesgoRule 
{ 
	
	private final DatosContablesProvider datosProvider;
	
	public AltaSolicitudRule(DatosContablesProvider datosProvider) {
        this.datosProvider = datosProvider;
    }
	
	@Override
	public void evaluate(RiesgoContext context)
	{
		  
      BigDecimal ventas = datosProvider.getVentasPromedio( context.getSolicitud().empresaId() ); 
      BigDecimal monto = context.getSolicitud().montoSolicitado();

      if( ventas != null && monto.compareTo( ventas.multiply( BigDecimal.valueOf(8) ) ) > 0 ) 
      { 
          context.setCurrentRisk(Riesgo.ALTO);
          context.addResult(new ReglaResult("AltaSolicitud", true, "Monto solicitado MAYOR a 8 veces el promedio"));
      }
 
	}

	@Override
	public int getPrioridad() {
		// TODO Auto-generated method stub
		return 2;
	}

	 
 
 
 
	
	

}
