package com.engine.rules;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.models.ReglaResult;
import com.models.Riesgo;
import com.models.RiesgoContext;
import com.models.RiesgoRule;
import com.providers.HistorialPagosProvider;

@Component
@Order(2)
public class HistorialExcelenteRule implements RiesgoRule
{
	private final HistorialPagosProvider pagosProvider;

    public HistorialExcelenteRule(HistorialPagosProvider pagosProvider) {
        this.pagosProvider = pagosProvider;
    }

	@Override
	public void evaluate(RiesgoContext context) 
	{
		
		if( pagosProvider.isPagoaEnOrden( context.getSolicitud().empresaId() ) ) 
		{
            context.setCurrentRisk(Riesgo.BAJO);
            context.addResult(new ReglaResult("Historial Excelente", true, "Pagos en orden y sin refinanciamiento"));
        }
	}

	@Override
	public int getPrioridad() {
		// TODO Auto-generated method stub
		return 4;
	}

	 

}