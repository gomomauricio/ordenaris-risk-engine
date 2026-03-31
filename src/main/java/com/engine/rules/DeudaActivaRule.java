package com.engine.rules;

import org.springframework.stereotype.Component;

 
import com.models.ReglaResult;
import com.models.Riesgo;
import com.models.RiesgoContext;
import com.models.RiesgoRule;
import com.providers.HistorialPagosProvider;

@Component
public class DeudaActivaRule implements RiesgoRule
{
	private final HistorialPagosProvider pagosProvider;

    public DeudaActivaRule(HistorialPagosProvider pagosProvider) {
        this.pagosProvider = pagosProvider;
    }

	@Override
	public void evaluate(RiesgoContext context) 
	{
		
		if( pagosProvider.getDiasDeudaVencida( context.getSolicitud().empresaId() ) > 90 ) 
		{
            context.setCurrentRisk(Riesgo.RECHAZADO);
            context.addResult(new ReglaResult("Deuda Activa", true, "Deuda vencida > 90 días"));
        } 
	}

	@Override
	public int getPrioridad() {
		// TODO Auto-generated method stub
		return 7;
	}

	 

}
